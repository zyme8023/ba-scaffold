package com.wt.admin.domain.dto.sys;

import lombok.Data;

@Data
public class SysUserInfoUpdateDTO {

    private Integer id;

    private String email;

    private String nickName;

    private String password;

    private String okPassword;

}
