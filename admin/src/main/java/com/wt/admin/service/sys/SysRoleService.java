package com.wt.admin.service.sys;


import com.wt.admin.domain.entity.sys.SysRoleEntity;
import com.wt.admin.domain.vo.SysRoleListVO;
import com.wt.admin.domain.vo.SysRoleVO;
import com.wt.admin.util.PageUtil;

import java.util.List;

public interface SysRoleService {


    SysRoleVO findRoleId(Integer roleId);

    SysRoleListVO find(PageUtil.PageDTO<SysRoleEntity> data);

    SysRoleEntity edit(SysRoleEntity data);

    SysRoleEntity del(SysRoleEntity data);

    List<SysRoleEntity> findAll();

}
