package com.wt.scaffold.domain.vo;

import com.wt.scaffold.domain.entity.sys.SysRoleEntity;
import com.wt.scaffold.domain.entity.sys.SysUserEntity;
import com.wt.scaffold.util.PageUtil;
import lombok.Data;

import java.util.List;

@Data
public class SysUserListVO {

    private PageUtil.PageVO<SysUserEntity> page;

    private List<SysRoleEntity> roles;

}
