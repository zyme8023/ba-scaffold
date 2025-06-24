package com.wt.admin.service.sys;

import com.wt.admin.domain.dto.sys.SysLogFindDTO;
import com.wt.admin.domain.entity.sys.SysOperationLogEntity;
import com.wt.admin.util.PageUtil;

import java.util.List;

public interface SysOperationLogService {

    PageUtil.PageVO<SysOperationLogEntity> find(PageUtil.PageDTO<SysLogFindDTO> data);

    void add(List<SysOperationLogEntity> logQueue);
}
