package com.ohgiraffers.section18.composite.example;

public class FileItem implements Item {

    private int size;

    public FileItem(int size) {
        this.size = size;
    }

    @Override
    public int size() {
        return size;
    }
}