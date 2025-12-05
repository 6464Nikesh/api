package com.api.api.models;

public class ResponseModel {
    Number code;
    String message;
    Object data;


    public ResponseModel(Number code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }


    public Number getCode() {
        return code;
    }

    public void setCode(Number code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
