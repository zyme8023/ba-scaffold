package com.wt.admin3.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wt.admin3.domain.dto.sys.SysLogFindDTO;
import com.wt.admin3.domain.entity.sys.SysOperationLogEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface SysOperationLogMapper extends BaseMapper<SysOperationLogEntity> {

    IPage<SysOperationLogEntity> find(Page<SysLogFindDTO> page,@Param("data") SysLogFindDTO data);

    @Delete("delete from sys_operation_log where create_time < #{date}")
    void clearByTime(@Param("date") String string);
}
