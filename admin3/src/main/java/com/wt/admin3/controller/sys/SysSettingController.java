package com.wt.admin3.controller.sys;


import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.domain.Req;
import com.wt.admin3.config.aspect.annotation.LogAno;
import com.wt.admin3.domain.entity.sys.SysMenuEntity;
import com.wt.admin3.domain.entity.sys.SysSettingEntity;
import com.wt.admin3.domain.vo.UserVO;
import com.wt.admin3.service.sys.SysMenuService;
import com.wt.admin3.service.sys.SysSettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("setting")
public class SysSettingController {

    @Resource
    private SysSettingService sysSettingService;

    @LogAno(name = "查询设置")
    @PostMapping("find")
    public Rep<SysSettingEntity> find(){
        return Rep.ok(sysSettingService.find(null));
    }

    @LogAno(name = "更新设置")
    @PostMapping("update")
    public Rep<SysSettingEntity> update(@RequestBody SysSettingEntity data){
        sysSettingService.edit(data);
        return Rep.ok();
    }


}
