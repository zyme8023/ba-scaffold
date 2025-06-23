package com.wt.admin.service.sys.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.symmetric.AES;
import com.aizuda.easy.security.properties.SecurityProperties;
import com.wt.admin.code.SysSettingCode;
import com.wt.admin.domain.dto.sys.SysUserInfoUpdateDTO;
import com.wt.admin.domain.dto.sys.SysUserLoginDTO;
import com.wt.admin.domain.dto.sys.SysUserPasswordDTO;
import com.wt.admin.domain.entity.sys.SysSettingEntity;
import com.wt.admin.domain.entity.sys.SysUserEntity;
import com.wt.admin.domain.vo.UserVO;
import com.wt.admin.service.sys.SysProxyService;
import com.wt.admin.service.sys.SysSettingService;
import com.wt.admin.service.sys.SysUserService;
import com.wt.admin.util.AssertUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SysProxyServiceImpl implements SysProxyService {

    @Resource
    private SysSettingService sysSettingService;
    @Resource
    private SysUserService sysUserService;

    @Override
    public SysUserEntity userEdit(SysUserEntity data) {
        SysSettingEntity sysSettingEntity = sysSettingService.find(null);
        AssertUtil.Boolean.isTrue(ObjectUtil.isEmpty(sysSettingEntity) ||
                ObjectUtil.isEmpty(sysSettingEntity.getUser()) ||
                ObjectUtil.isEmpty(sysSettingEntity.getUser().getPasswordInit())
        , SysSettingCode.SETTING_CODE_1305);
        data.setPassword(sysSettingEntity.getUser().getPasswordInit());
        return sysUserService.edit(data);
    }

    @Override
    public SysUserEntity userInitPassword(SysUserPasswordDTO data) {
        SysSettingEntity sysSettingEntity = sysSettingService.find(null);
        AssertUtil.Boolean.isTrue(ObjectUtil.isEmpty(sysSettingEntity) ||
                        ObjectUtil.isEmpty(sysSettingEntity.getUser()) ||
                        ObjectUtil.isEmpty(sysSettingEntity.getUser().getPasswordInit())
                , SysSettingCode.SETTING_CODE_1305);
        data.setPassword(sysSettingEntity.getUser().getPasswordInit());
        data.setOkPassword(sysSettingEntity.getUser().getPasswordInit());
        return sysUserService.updatePassword(data);
    }

    @Override
    public UserVO login(SysUserLoginDTO data) {
        String password = data.getPassword();
        UserVO login = sysUserService.login(data);
        SysSettingEntity sysSettingEntity = sysSettingService.find(null);
        Boolean forcedModification = sysSettingEntity.getUser().getForcedModification();
        login.setUpdate(forcedModification && sysSettingEntity.getUser().getPasswordInit().equals(password));
        return login;
    }

    @Override
    public SysUserEntity userUpdateInfo(SysUserInfoUpdateDTO data) {
        SysSettingEntity sysSettingEntity = sysSettingService.find(null);
        AssertUtil.Boolean.isTrue(ObjectUtil.isEmpty(sysSettingEntity) ||
                        ObjectUtil.isEmpty(sysSettingEntity.getUser()) ||
                        ObjectUtil.isEmpty(sysSettingEntity.getUser().getPasswordInit())
                , SysSettingCode.SETTING_CODE_1305);
        sysSettingService.check(data.getPassword(), sysSettingEntity.getUser());
        return sysUserService.updateInfo(data);
    }


    @Override
    public SysSettingService getSysSettingService() {
        return this.sysSettingService;
    }

    @Override
    public SysUserService getSysUserService() {
        return this.sysUserService;
    }
}
