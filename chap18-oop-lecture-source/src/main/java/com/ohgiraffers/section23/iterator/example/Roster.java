package com.ohgiraffers.section23.iterator.example;

public class Roster {

    private String[] names = new String[10];
    private int count;

    public void add(String name) {
        names[count] = name;
        count = count + 1;
    }

    public NameIterator iterator() {
        return new NameIterator(names, count);
    }
}