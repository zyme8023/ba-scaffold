package com.wt.admin3.controller.sys;


import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.domain.Req;
import com.wt.admin3.config.aspect.annotation.LogAno;
import com.wt.admin3.domain.entity.sys.SysMenuEntity;
import com.wt.admin3.domain.vo.UserVO;
import com.wt.admin3.service.sys.SysMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("menu")
public class SysMenuController {

    @Resource
    private SysMenuService sysMenuService;

    @LogAno(name = "菜单列表")
    @PostMapping("find")
    public Rep<List<SysMenuEntity>> find(@RequestBody SysMenuEntity data){
        return Rep.ok(sysMenuService.find(data));
    }

    @LogAno(name = "修改或添加菜单")
    @PostMapping("edit")
    public Rep<SysMenuEntity> edit(@RequestBody SysMenuEntity data){
        return Rep.ok(sysMenuService.edit(data));
    }

    @LogAno(name = "删除菜单")
    @PostMapping("del")
    public Rep<SysMenuEntity> del(@RequestBody SysMenuEntity data){
        return Rep.ok(sysMenuService.del(data));
    }

}
