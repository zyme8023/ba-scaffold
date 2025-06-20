package com.wt.admin.domain.vo;

import com.wt.admin.domain.entity.sys.SysMenuEntity;
import com.wt.admin.domain.entity.sys.SysRoleEntity;
import com.wt.admin.util.PageUtil;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleListVO {

    private PageUtil.PageVO<SysRoleEntity> page;

    private List<SysMenuEntity> menus;

}
