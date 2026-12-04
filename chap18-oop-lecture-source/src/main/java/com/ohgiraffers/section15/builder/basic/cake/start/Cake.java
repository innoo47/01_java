package com.ohgiraffers.section15.builder.basic.cake.start;

public class Cake {

    private String flavor;
    private int size;
    private String message;

    public Cake(String flavor, int size, String message) {
        this.flavor = flavor;
        this.size = size;
        this.message = message;
    }

    public String describe() {
        return flavor + " 케이크 " + size + "호, 문구: " + message;
    }
}