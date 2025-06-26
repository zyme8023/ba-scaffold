package com.wt.admin3.service.sys;

import com.wt.admin3.domain.dto.sys.SysUserInfoUpdateDTO;
import com.wt.admin3.domain.dto.sys.SysUserLoginDTO;
import com.wt.admin3.domain.dto.sys.SysUserPasswordDTO;
import com.wt.admin3.domain.entity.sys.SysUserEntity;
import com.wt.admin3.domain.vo.SysUserListVO;
import com.wt.admin3.domain.vo.UserVO;
import com.wt.admin3.util.PageUtil;

import java.util.Map;
import java.util.function.Consumer;

public interface SysUserService{

    UserVO login(SysUserLoginDTO data);

    SysUserListVO find(PageUtil.PageDTO<SysUserEntity> data);

    SysUserEntity edit(SysUserEntity data);

    Map<String,Object> code();

    SysUserEntity updatePassword(SysUserPasswordDTO data);

    SysUserEntity del(SysUserEntity data);

    SysUserEntity info(UserVO user);

    SysUserEntity updateInfo(SysUserInfoUpdateDTO data, String token);

}
