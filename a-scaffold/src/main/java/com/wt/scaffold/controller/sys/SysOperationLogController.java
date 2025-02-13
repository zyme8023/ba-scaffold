package com.wt.scaffold.controller.sys;

import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.domain.Req;
import com.wt.scaffold.domain.dto.sys.SysLogFindDTO;
import com.wt.scaffold.domain.entity.sys.SysOperationLogEntity;
import com.wt.scaffold.domain.vo.UserVO;
import com.wt.scaffold.service.sys.SysOperationLogService;
import com.wt.scaffold.util.PageUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("operationLog")
public class SysOperationLogController {

    @Resource
    private SysOperationLogService sysOperationLogService;

    @PostMapping("find")
    public Rep<PageUtil.PageVO<SysOperationLogEntity>> find(@RequestBody Req<PageUtil.PageDTO<SysLogFindDTO>, UserVO> req){
        return Rep.ok(sysOperationLogService.find(req.getData()));
    }

}
