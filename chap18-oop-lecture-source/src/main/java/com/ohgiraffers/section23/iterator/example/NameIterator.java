package com.ohgiraffers.section23.iterator.example;

public class NameIterator {

    private String[] names;
    private int count;
    private int position;

    public NameIterator(String[] names, int count) {
        this.names = names;
        this.count = count;
    }

    public boolean hasNext() {
        return position < count;
    }

    public String next() {
        String name = names[position];
        position = position + 1;
        return name;
    }
}