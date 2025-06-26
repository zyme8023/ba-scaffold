package com.wt.admin3.domain.vo;

import com.wt.admin3.domain.entity.sys.SysMenuEntity;
import com.wt.admin3.domain.entity.sys.SysRoleEntity;
import com.wt.admin3.util.PageUtil;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleListVO {

    private PageUtil.PageVO<SysRoleEntity> page;

    private List<SysMenuEntity> menus;

}
