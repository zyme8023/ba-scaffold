package com.wt.admin.domain.vo;

import com.wt.admin.domain.entity.sys.SysRoleEntity;
import com.wt.admin.domain.entity.sys.SysUserEntity;
import com.wt.admin.util.PageUtil;
import lombok.Data;

import java.util.List;

@Data
public class SysUserListVO {

    private PageUtil.PageVO<SysUserEntity> page;

    private List<SysRoleEntity> roles;

}
