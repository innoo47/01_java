package com.ohgiraffers.section15.builder.basic.request.start;

public class RequestBuilder {

    // TODO 단계 1: 필드 네 개와 url을 받는 생성자를 만들고, 맨 아래에 그 값으로 Request를 만들어 돌려주는 build 메소드를 만든다
    private String url;
    private String method = "GET";
    private String header = "없음";
    private String body = "없음";

    public RequestBuilder(String url) {
        this.url = url;
    }

    public RequestBuilder method(String method) {
        this.method = method;
        return this;
    }

    public RequestBuilder header(String header) {
        this.header = header;
        return this;
    }

    public RequestBuilder body(String body) {
        this.body = body;
        return this;
    }

    public Request build() {
        return new Request(url, method, header, body);
    }

    // TODO 단계 2: 생성자와 build 사이에 method·header·body 메소드를 하나씩 만든다. 받은 값을 필드에 넣고 this를 돌려준다
}