package com.wt.scaffold.domain.vo;

import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleVO {

    private String name;

    private List<SysMenuEntity> menus;

}
