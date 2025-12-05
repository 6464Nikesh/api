package com.api.api.models;

public class AuthResponseModel {
    Number code;
    String message;
    String token;
    Object data;


    public AuthResponseModel(Number code, String message, Object data, String token) {
        this.code = code;
        this.token = token;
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

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
