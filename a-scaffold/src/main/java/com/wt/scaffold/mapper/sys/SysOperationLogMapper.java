package com.wt.scaffold.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wt.scaffold.domain.dto.sys.SysLogFindDTO;
import com.wt.scaffold.domain.dto.sys.SysUserLoginDTO;
import com.wt.scaffold.domain.entity.sys.SysOperationLogEntity;
import com.wt.scaffold.domain.entity.sys.SysRoleEntity;
import com.wt.scaffold.domain.entity.sys.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SysOperationLogMapper extends BaseMapper<SysOperationLogEntity> {

    IPage<SysOperationLogEntity> find(Page<SysLogFindDTO> page,@Param("data") SysLogFindDTO data);

}
