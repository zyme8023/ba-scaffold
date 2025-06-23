package com.wt.admin.service.sys;

import com.wt.admin.domain.dto.sys.SysUserInfoUpdateDTO;
import com.wt.admin.domain.dto.sys.SysUserLoginDTO;
import com.wt.admin.domain.dto.sys.SysUserPasswordDTO;
import com.wt.admin.domain.entity.sys.SysSettingEntity;
import com.wt.admin.domain.entity.sys.SysUserEntity;
import com.wt.admin.domain.vo.SysUserListVO;
import com.wt.admin.domain.vo.UserVO;
import com.wt.admin.util.AssertUtil;
import com.wt.admin.util.PageUtil;

import java.util.Map;

public interface SysSettingService {


    SysSettingEntity find(SysSettingEntity data);

    void edit(SysSettingEntity data);

    boolean check(String password,SysSettingEntity.User data);
}
