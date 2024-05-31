package com.wt.scaffold.service.sys;

import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import java.util.List;


public interface SysMenuService {

    List<SysMenuEntity> find(SysMenuEntity data);

    SysMenuEntity edit(SysMenuEntity data);

    List<SysMenuEntity> findMenu(List<Integer> menuIds,boolean toTree);

    SysMenuEntity del(SysMenuEntity data);
}
