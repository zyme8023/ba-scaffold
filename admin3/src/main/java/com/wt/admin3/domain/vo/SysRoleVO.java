package com.wt.admin3.domain.vo;

import com.wt.admin3.domain.entity.sys.SysMenuEntity;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleVO {

    private String name;

    private List<SysMenuEntity> menus;

}
