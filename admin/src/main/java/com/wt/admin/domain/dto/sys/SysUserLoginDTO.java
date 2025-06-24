package com.wt.admin.domain.dto.sys;

import com.wt.admin.domain.entity.sys.SysSettingEntity;
import lombok.Data;

@Data
public class SysUserLoginDTO {

    private String account;

    private String password;

    private String code;

    private String clientIP;

    private Integer tokenExpired;
}
