package com.wt.admin3.service.sys;

import com.wt.admin3.domain.dto.sys.SysUserInfoUpdateDTO;
import com.wt.admin3.domain.dto.sys.SysUserLoginDTO;
import com.wt.admin3.domain.dto.sys.SysUserPasswordDTO;
import com.wt.admin3.domain.entity.sys.SysUserEntity;
import com.wt.admin3.domain.vo.UserVO;

public interface SysProxyService {



    SysUserEntity userEdit(SysUserEntity data);
    SysUserEntity userInitPassword(SysUserPasswordDTO data);
    UserVO login(SysUserLoginDTO data);
    SysUserEntity userUpdateInfo(SysUserInfoUpdateDTO data,String token);



    SysSettingService getSysSettingService();
    SysUserService getSysUserService();



}
