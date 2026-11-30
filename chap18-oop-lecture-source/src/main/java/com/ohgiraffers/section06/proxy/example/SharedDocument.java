package com.ohgiraffers.section06.proxy.example;

public class SharedDocument implements Document {

    private String content;

    public SharedDocument(String content) {
        this.content = content;
    }

    @Override
    public String read() {
        return content;
    }
}