package com.wt.admin3.code;

import com.aizuda.easy.security.exp.IErrorCode;

import java.text.MessageFormat;

public enum SysUserCode implements IErrorCode {
    USER_CODE_1000(1000, "账号或密码不能为空"),
    USER_CODE_1001(1001, "请进行验证"),
    USER_CODE_1002(1002, "验证失效，重新验证"),
    USER_CODE_1003(1003, "账号或密码错误"),
    USER_CODE_1004(1004, "密码不能为空"),
    USER_CODE_1005(1005, "id不能为空"),
    USER_CODE_1006(1006, "账号不能为空且不能小于{0}位"),
    USER_CODE_1007(1007, "名称不能为空"),
    USER_CODE_1008(1008, "邮箱不能为空"),
    USER_CODE_1009(1009, "两次密码不一致"),
    USER_CODE_1010(1010, "新密码不能为上次的密码"),
    USER_CODE_1011(1011, "输入超过输入{0}限制，请等{1}分钟再尝试"),
    USER_CODE_1012(1012, "账号已被停用"),
    ;


    private Integer code;
    private String msg;

    SysUserCode(Integer code, String msg) {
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
