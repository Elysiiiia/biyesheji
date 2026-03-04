package com.example.system.common;

import java.io.Serial;
import java.io.Serializable;

public class BaseResponse<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int code;
    private String msg;
    private T data;
    private String desc;

    public BaseResponse(int code, String msg, T data, String desc) {
        this.code = code;
        this.msg = msg;
        this.data = data;
        this.desc = desc;
    }

    public BaseResponse(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public BaseResponse(int code, T data) {
        this.code = code;
        this.data = data;
    }

    public BaseResponse(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public BaseResponse(int code, String msg, String desc) {
    }



}
