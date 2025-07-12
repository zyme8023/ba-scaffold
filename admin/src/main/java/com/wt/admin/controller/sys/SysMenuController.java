package com.wt.admin.controller.sys;


import com.aizuda.easy.security.domain.Rep;
import com.wt.admin.config.aspect.annotation.LogAno;
import com.wt.admin.domain.entity.sys.SysMenuEntity;
import com.wt.admin.service.sys.SysMenuService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("menu")
public class SysMenuController {

    @Resource
    private SysMenuService sysMenuService;

    @LogAno(name = "菜单列表")
    @PostMapping("find")
    public Rep<List<SysMenuEntity>> findMenus(@RequestBody SysMenuEntity data){
        return Rep.ok(sysMenuService.find(data));
    }

    @LogAno(name = "修改或添加菜单")
    @PostMapping("edit")
    public Rep<SysMenuEntity> editMenu(@RequestBody SysMenuEntity data){
        return Rep.ok(sysMenuService.edit(data));
    }

    @LogAno(name = "删除菜单")
    @PostMapping("del")
    public Rep<SysMenuEntity> delMenu(@RequestBody SysMenuEntity data){
        return Rep.ok(sysMenuService.del(data));
    }

}
