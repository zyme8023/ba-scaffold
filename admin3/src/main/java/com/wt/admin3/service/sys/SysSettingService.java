package com.wt.admin3.service.sys;

import com.wt.admin3.domain.dto.sys.SysUserInfoUpdateDTO;
import com.wt.admin3.domain.dto.sys.SysUserLoginDTO;
import com.wt.admin3.domain.dto.sys.SysUserPasswordDTO;
import com.wt.admin3.domain.entity.sys.SysSettingEntity;
import com.wt.admin3.domain.entity.sys.SysUserEntity;
import com.wt.admin3.domain.vo.SysUserListVO;
import com.wt.admin3.domain.vo.UserVO;
import com.wt.admin3.util.AssertUtil;
import com.wt.admin3.util.PageUtil;

import java.util.Map;

public interface SysSettingService {

    void init();

    SysSettingEntity find(SysSettingEntity data);

    void edit(SysSettingEntity data);

    void check(String password,SysSettingEntity.User data);
}
