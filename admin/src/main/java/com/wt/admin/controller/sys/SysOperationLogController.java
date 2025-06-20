package com.wt.admin.controller.sys;

import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.domain.Req;
import com.wt.admin.domain.dto.sys.SysLogFindDTO;
import com.wt.admin.domain.entity.sys.SysOperationLogEntity;
import com.wt.admin.domain.vo.UserVO;
import com.wt.admin.service.sys.SysOperationLogService;
import com.wt.admin.util.PageUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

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
