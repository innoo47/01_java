package com.ohgiraffers.section23.iterator.example;

public class PlainRoster {

    private String[] names = new String[10];
    private int count;

    public void add(String name) {
        names[count] = name;
        count = count + 1;
    }

    public String[] getNames() {
        return names;
    }

    public int getCount() {
        return count;
    }
}