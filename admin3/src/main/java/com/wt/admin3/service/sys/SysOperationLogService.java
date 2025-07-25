package com.wt.admin3.service.sys;

import com.wt.admin3.domain.dto.sys.SysLogFindDTO;
import com.wt.admin3.domain.entity.sys.SysOperationLogEntity;
import com.wt.admin3.util.PageUtil;

import java.util.List;

public interface SysOperationLogService {

    PageUtil.PageVO<SysOperationLogEntity> find(PageUtil.PageDTO<SysLogFindDTO> data);

    void add(List<SysOperationLogEntity> logQueue);

    void clear();
}
