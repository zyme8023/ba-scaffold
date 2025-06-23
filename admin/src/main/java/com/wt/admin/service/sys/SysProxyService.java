package com.wt.admin.service.sys;

import com.wt.admin.domain.dto.sys.SysUserPasswordDTO;
import com.wt.admin.domain.entity.sys.SysUserEntity;

public interface SysProxyService {



    SysUserEntity userEdit(SysUserEntity data);
    SysUserEntity userInitPassword(SysUserPasswordDTO data);





    SysSettingService getSysSettingService();
    SysUserService getSysUserService();


}
