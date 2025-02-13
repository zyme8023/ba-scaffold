package com.wt.scaffold.controller.sys;

import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.domain.Req;
import com.wt.scaffold.config.aspect.annotation.LogAno;
import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import com.wt.scaffold.domain.entity.sys.SysRoleEntity;
import com.wt.scaffold.domain.vo.SysRoleListVO;
import com.wt.scaffold.domain.vo.UserVO;

import com.wt.scaffold.service.sys.SysRoleService;
import com.wt.scaffold.util.PageUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("role")
public class SysRoleController {

    @Resource
    private SysRoleService sysRoleService;

    @LogAno(name = "角色列表")
    @PostMapping("find")
    public Rep<SysRoleListVO> find(@RequestBody Req<PageUtil.PageDTO<SysRoleEntity>,UserVO> req){
        return Rep.ok(sysRoleService.find(req.getData()));
    }

    @LogAno(name = "修改或添加角色")
    @PostMapping("edit")
    public Rep<SysRoleEntity> edit(@RequestBody Req<SysRoleEntity,UserVO> req){
        return Rep.ok(sysRoleService.edit(req.getData()));
    }

    @LogAno(name = "删除角色")
    @PostMapping("del")
    public Rep<SysRoleEntity> del(@RequestBody Req<SysRoleEntity,UserVO> req){
        return Rep.ok(sysRoleService.del(req.getData()));
    }
}
