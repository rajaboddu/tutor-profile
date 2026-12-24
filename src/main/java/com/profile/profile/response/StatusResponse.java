package com.profile.profile.response;

public class StatusResponse {

    private int code;

    private String msg;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public StatusResponse withCode(int code){
        this.code = code;
        return this;
    }

    public StatusResponse withMsg(String msg){
        this.msg = msg;
        return this;
    }
}
