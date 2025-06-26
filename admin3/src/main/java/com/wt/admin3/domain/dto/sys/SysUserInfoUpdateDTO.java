package com.wt.admin3.domain.dto.sys;

import lombok.Data;

import java.util.Date;

@Data
public class SysUserInfoUpdateDTO {

    private Integer id;

    private String email;

    private String nickName;

    private String password;

    private String okPassword;

    private Boolean update;

    private String passwordInit;

    private Date expiredTime;
}
