package com.wt.admin.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wt.admin.domain.dto.sys.SysUserLoginDTO;
import com.wt.admin.domain.entity.sys.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface SysUserMapper extends BaseMapper<SysUserEntity> {

    IPage<SysUserEntity> find(Page<SysUserEntity> page, @Param("data") SysUserEntity sysUserEntity);

    SysUserEntity findByAccountAndPassword(@Param("data") SysUserLoginDTO data);

}
