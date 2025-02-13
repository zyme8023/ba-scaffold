package com.wt.scaffold.config.security;

import cn.hutool.core.lang.TypeReference;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import cn.hutool.jwt.JWT;
import com.aizuda.easy.security.code.BasicCode;
import com.aizuda.easy.security.domain.LocalEntity;
import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.exp.impl.BasicException;
import com.aizuda.easy.security.handler.RepFunctionHandler;
import com.aizuda.easy.security.handler.ReqFunctionHandler;
import com.aizuda.easy.security.util.LocalUtil;
//import com.aizuda.easyManagerTool.config.TenantConfig;
//import com.aizuda.easyManagerTool.domain.entity.setting.SettingUserEntity;
//import com.aizuda.easyManagerTool.domain.vo.setting.SettingUserVO;
import com.wt.scaffold.config.cache.Cache;
import com.wt.scaffold.config.prop.IndexProp;
import com.wt.scaffold.domain.vo.UserVO;
import lombok.Data;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RenewalHandler implements ReqFunctionHandler, RepFunctionHandler {

    @Resource
    Cache<String,UserVO> userCache;

    @Resource
    IndexProp indexProp;

    @Override
    public String exec(HttpServletRequest request, String json) throws BasicException, IOException {
        LocalEntity localEntity = LocalUtil.getLocalEntity();
        if(localEntity.getProject()){
            return json;
        }
        String token = request.getHeader("token");
        JWT jwt = JWT.of(token);
        // 判断token 是否过期
        long exp = Long.valueOf(jwt.getPayload("exp").toString());
        if(System.currentTimeMillis() > exp){
            throw new BasicException(BasicCode.BASIC_CODE_401);
        }
        return json;
    }


    @Override
    public Integer getIndex() {
        return 10;
    }

    @Override
    public String exec(HttpServletResponse response, String json) throws BasicException, IOException {
        return json;
    }


}
