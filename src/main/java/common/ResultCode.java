package com.stu.helloserver.common;

public enum ResultCode {
    SUCCESS(200,"操作成功"),
    ERROR(500,"系统错误");

    private Integer code;
    private String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}