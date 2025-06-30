package com.wt.admin3.controller.sys;

import com.aizuda.easy.security.domain.Rep;
import com.aizuda.easy.security.domain.Req;
import com.wt.admin3.domain.dto.sys.SysLogFindDTO;
import com.wt.admin3.domain.entity.sys.SysOperationLogEntity;
import com.wt.admin3.domain.vo.UserVO;
import com.wt.admin3.service.sys.SysOperationLogService;
import com.wt.admin3.util.PageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

@RestController
@RequestMapping("operationLog")
public class SysOperationLogController {

    @Resource
    private SysOperationLogService sysOperationLogService;

    @PostMapping("find")
    public Rep<PageUtil.PageVO<SysOperationLogEntity>> find(@RequestBody PageUtil.PageDTO<SysLogFindDTO> data){
        return Rep.ok(sysOperationLogService.find(data));
    }

}
