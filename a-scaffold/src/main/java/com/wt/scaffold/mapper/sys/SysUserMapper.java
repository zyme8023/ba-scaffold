package com.wt.scaffold.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wt.scaffold.domain.dto.sys.SysUserLoginDTO;
import com.wt.scaffold.domain.entity.sys.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface SysUserMapper extends BaseMapper<SysUserEntity> {

    IPage<SysUserEntity> find(Page<SysUserEntity> page, @Param("data") SysUserEntity sysUserEntity);

    SysUserEntity findByAccountAndPassword(@Param("data") SysUserLoginDTO data);
}
