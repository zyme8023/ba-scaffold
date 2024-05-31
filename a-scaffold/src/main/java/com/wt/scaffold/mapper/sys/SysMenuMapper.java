package com.wt.scaffold.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wt.scaffold.domain.dto.sys.SysUserLoginDTO;
import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import com.wt.scaffold.domain.entity.sys.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SysMenuMapper extends BaseMapper<SysMenuEntity> {

    List<SysMenuEntity> findByIds(@Param("ids") List<Integer> menuIds);

    @Select("select * from sys_menu order by order_num")
    List<SysMenuEntity> selectAll();
}
