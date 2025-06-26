package com.wt.admin3.domain.dto.sys;

import lombok.Data;

import java.util.Date;

@Data
public class SysUserPasswordDTO {

    private Integer id;

    private String password;

    private String okPassword;

    private Date expiredTime;
}
