package com.wt.admin.domain.vo;

import com.wt.admin.domain.entity.sys.SysMenuEntity;
import lombok.Data;

import java.util.List;

@Data
public class SysRoleVO {

    private String name;

    private List<SysMenuEntity> menus;

}
