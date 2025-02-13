package com.wt.scaffold.service.sys.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wt.scaffold.domain.dto.sys.SysLogFindDTO;
import com.wt.scaffold.domain.entity.sys.SysMenuEntity;
import com.wt.scaffold.domain.entity.sys.SysOperationLogEntity;
import com.wt.scaffold.mapper.sys.SysMenuMapper;
import com.wt.scaffold.mapper.sys.SysOperationLogMapper;
import com.wt.scaffold.service.sys.SysOperationLogService;
import com.wt.scaffold.util.PageUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

@Service
public class SysOperationLogServiceImpl  extends ServiceImpl<SysOperationLogMapper, SysOperationLogEntity> implements SysOperationLogService {

    @Resource
    private SysOperationLogMapper sysOperationLogMapper;

    @Override
    public PageUtil.PageVO<SysOperationLogEntity> find(PageUtil.PageDTO<SysLogFindDTO> data) {
        return PageUtil.findPage(data, (page) -> sysOperationLogMapper.find(page,data.getData()));
    }

    @Override
    public void add(SysOperationLogEntity poll) {
        save(poll);
    }

}
