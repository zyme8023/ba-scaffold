package com.wt.admin3.domain.vo;

import com.wt.admin3.domain.entity.sys.SysRoleEntity;
import com.wt.admin3.domain.entity.sys.SysUserEntity;
import com.wt.admin3.util.PageUtil;
import lombok.Data;

import java.util.List;

@Data
public class SysUserListVO {

    private PageUtil.PageVO<SysUserEntity> page;

    private List<SysRoleEntity> roles;

}
