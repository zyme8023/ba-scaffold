package com.wt.admin.config;


import com.aizuda.easy.security.exp.IErrorCode;
import lombok.Data;

@Data
public class CheckException extends RuntimeException{

    private Integer code;
    private String msg;

    private CheckException(){
    }

    public CheckException(Integer code, String msg){
        super(msg);
        this.code = code;
        this.msg = msg;
    }

    public CheckException(IErrorCode iErrorCode){
        super(iErrorCode.getMsg());
        this.code = iErrorCode.getCode();
        this.msg = iErrorCode.getMsg();
    }

    public CheckException(IErrorCode iErrorCode,Object... args){
        super(iErrorCode.getMsg());
        this.code = iErrorCode.getCode();
        this.msg = String.format(iErrorCode.getMsg(),args);
    }

}
