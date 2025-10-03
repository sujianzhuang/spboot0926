package com.zz.spboot0926.config;

import lombok.Data;

@Data
public class BusinessErrorException extends RuntimeException {
    private String code;
    private String message;
    //构造方法的参数: 枚举类对象
    public BusinessErrorException(BusinessMsgEnum businessMsgEnum) {
        this.code = businessMsgEnum.getCode();
        this.message = businessMsgEnum.getMsg();
    }
//    public BusinessErrorException(String code, String message) {
//        this.code = code;
//        this.message = message;
//    }
}
