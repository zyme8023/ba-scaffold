package com.wt.admin3.service.sys.impl;

import cn.hutool.core.util.ObjectUtil;
import com.aizuda.easy.security.code.BasicCode;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wt.admin3.code.SysMenuCode;
import com.wt.admin3.domain.entity.sys.SysMenuEntity;
import com.wt.admin3.mapper.sys.SysMenuMapper;
import com.wt.admin3.service.sys.SysMenuService;
import com.wt.admin3.util.AssertUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenuEntity> implements SysMenuService {

    @Resource
    private SysMenuMapper sysMenuMapper;

    @Override
    public List<SysMenuEntity> find(SysMenuEntity data) {
        List<SysMenuEntity> menus = sysMenuMapper.selectAll();
        List<SysMenuEntity> newMenu = new ArrayList<>();
        toTree(menus,newMenu,0);
        return newMenu;
    }

    @Override
    public SysMenuEntity edit(SysMenuEntity data) {
        AssertUtil.objIsNull(data.getMenuName(), SysMenuCode.MENU_CODE_1200);
        AssertUtil.objIsNull(data.getPath(), SysMenuCode.MENU_CODE_1201);
        if(ObjectUtil.isEmpty(data.getParent())){
            data.setParent(0);
        }
        saveOrUpdate(data);
        return data;
    }

    @Override
    public List<SysMenuEntity> findMenu(List<Integer> menuIds,boolean toTree) {
        List<SysMenuEntity> menus = sysMenuMapper.findByIds(menuIds);
        List<SysMenuEntity> newMenu = new ArrayList<>();
        if(toTree){
            toTree(menus,newMenu,0);
            menus = newMenu;
        }
        return menus;
    }

    @Override
    public SysMenuEntity del(SysMenuEntity data) {
        AssertUtil.objIsNull(data.getId(), BasicCode.BASIC_CODE_99998);
        sysMenuMapper.deleteById(data.getId());
        return null;
    }

    private void toTree(List<SysMenuEntity> menus,List<SysMenuEntity> newMenu,Integer parent){
        boolean b = menus.stream().anyMatch(i -> parent.equals(i.getParent()));
        if(!b){
            return;
        }
        menus.stream().forEach(i -> {
            if(!parent.equals(i.getParent())){
                return;
            }
            newMenu.add(i);
            List<SysMenuEntity> children = i.getChildren();
            toTree(menus,children,i.getId());
        });
    }

}
