package com.wt.admin.domain.dto.sys;

import com.wt.admin.util.AssertUtil;
import lombok.Data;

@Data
public class SysUserInfoUpdateDTO {

    private Integer id;

    private String email;

    private String nickName;

    private String password;

    private String okPassword;

    private Boolean update;

    private String passwordInit;
}
