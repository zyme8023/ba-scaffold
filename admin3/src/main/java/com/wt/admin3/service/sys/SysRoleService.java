package com.wt.admin3.service.sys;


import com.wt.admin3.domain.entity.sys.SysRoleEntity;
import com.wt.admin3.domain.vo.SysRoleListVO;
import com.wt.admin3.domain.vo.SysRoleVO;
import com.wt.admin3.util.PageUtil;

import java.util.List;

public interface SysRoleService {


    SysRoleVO findRoleId(Integer roleId);

    SysRoleListVO find(PageUtil.PageDTO<SysRoleEntity> data);

    SysRoleEntity edit(SysRoleEntity data);

    SysRoleEntity del(SysRoleEntity data);

    List<SysRoleEntity> findAll();

}
