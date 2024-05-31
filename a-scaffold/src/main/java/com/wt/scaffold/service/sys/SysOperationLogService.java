package com.wt.scaffold.service.sys;

import com.wt.scaffold.domain.dto.sys.SysLogFindDTO;
import com.wt.scaffold.domain.entity.sys.SysOperationLogEntity;
import com.wt.scaffold.util.PageUtil;

import java.util.List;

public interface SysOperationLogService {

    PageUtil.PageVO<SysOperationLogEntity> find(PageUtil.PageDTO<SysLogFindDTO> data);

    void add(SysOperationLogEntity poll);
}
