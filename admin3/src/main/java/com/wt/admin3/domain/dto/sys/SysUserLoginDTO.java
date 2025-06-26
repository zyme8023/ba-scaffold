package com.wt.admin3.domain.dto.sys;

import com.wt.admin3.domain.entity.sys.SysSettingEntity;
import lombok.Data;

@Data
public class SysUserLoginDTO {

    private String account;

    private String password;

    private String code;

    private String clientIP;

    private Integer tokenExpired;
}
