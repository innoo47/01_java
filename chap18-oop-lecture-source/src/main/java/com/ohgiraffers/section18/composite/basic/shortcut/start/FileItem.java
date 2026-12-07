package com.ohgiraffers.section18.composite.basic.shortcut.start;

/* 파일 하나다. 이 파일은 그대로 쓴다. */
public class FileItem implements Item {

    private String name;
    private int size;

    public FileItem(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public int size() {
        return size;
    }
}