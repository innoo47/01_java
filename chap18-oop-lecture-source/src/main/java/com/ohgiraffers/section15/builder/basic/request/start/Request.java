package com.ohgiraffers.section15.builder.basic.request.start;

public class Request {

    private String url;
    private String method;
    private String header;
    private String body;

    public Request(String url, String method, String header, String body) {
        this.url = url;
        this.method = method;
        this.header = header;
        this.body = body;
    }

    public String describe() {
        return method + " " + url + ", 머리글: " + header + ", 본문: " + body;
    }
}