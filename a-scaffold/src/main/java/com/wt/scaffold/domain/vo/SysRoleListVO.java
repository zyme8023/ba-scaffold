package com.wt.scaffold.domain.vo;

import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import com.wt.scaffold.domain.entity.sys.SysRoleEntity;
import com.wt.scaffold.util.PageUtil;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleListVO {

    private PageUtil.PageVO<SysRoleEntity> page;

    private List<SysMenuEntity> menus;

}
