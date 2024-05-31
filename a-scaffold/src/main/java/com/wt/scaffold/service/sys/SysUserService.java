package com.wt.scaffold.service.sys;

import com.wt.scaffold.domain.dto.sys.SysUserInfoUpdateDTO;
import com.wt.scaffold.domain.dto.sys.SysUserLoginDTO;
import com.wt.scaffold.domain.dto.sys.SysUserPasswordDTO;
import com.wt.scaffold.domain.entity.sys.SysUserEntity;
import com.wt.scaffold.domain.vo.SysUserListVO;
import com.wt.scaffold.domain.vo.UserVO;
import com.wt.scaffold.util.PageUtil;

import java.util.Map;

public interface SysUserService{

    UserVO login(SysUserLoginDTO data);

    SysUserListVO find(PageUtil.PageDTO<SysUserEntity> data);

    SysUserEntity edit(SysUserEntity data);

    Map<String,Object> code();

    SysUserEntity updatePassword(SysUserPasswordDTO data);

    SysUserEntity del(SysUserEntity data);

    SysUserEntity info(UserVO user);

    SysUserEntity updateInfo(SysUserInfoUpdateDTO data);
}
