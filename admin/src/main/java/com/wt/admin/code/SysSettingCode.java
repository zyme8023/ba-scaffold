package com.wt.admin.code;

import com.aizuda.easy.security.exp.IErrorCode;

public enum SysSettingCode implements IErrorCode {
    SETTING_CODE_1300(1300, "密码长度不能为空或小于6位"),
    SETTING_CODE_1301(1301, "初始化密码不能为空或小于6位"),
    SETTING_CODE_1302(1302, "密码失效不能为空或小于1天"),
    SETTING_CODE_1303(1303, "会话失效不能为空或小于1天"),
    SETTING_CODE_1304(1304, "初始化密码校验不通过"),
    SETTING_CODE_1305(1305, "用户安全设置不能为空"),
    ;


    private Integer code;
    private String msg;

    SysSettingCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }
}
