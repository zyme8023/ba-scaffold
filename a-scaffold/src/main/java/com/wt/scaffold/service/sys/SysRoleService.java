package com.wt.scaffold.service.sys;


import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import com.wt.scaffold.domain.entity.sys.SysRoleEntity;
import com.wt.scaffold.domain.vo.SysRoleListVO;
import com.wt.scaffold.domain.vo.SysRoleVO;
import com.wt.scaffold.util.PageUtil;

import java.util.List;

public interface SysRoleService {


    SysRoleVO findRoleId(Integer roleId);

    SysRoleListVO find(PageUtil.PageDTO<SysRoleEntity> data);

    SysRoleEntity edit(SysRoleEntity data);

    SysRoleEntity del(SysRoleEntity data);

    List<SysRoleEntity> findAll();

}
