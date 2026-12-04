package com.ohgiraffers.section11.solid.bookstore.solution;

public class AudioBook implements Product {

    private String title;
    private int price;

    public AudioBook(String title, int price) {
        this.title = title;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean canSell(int quantity) {
        return true;
    }

    @Override
    public void sell(int quantity) {
    }

    @Override
    public boolean needsShipping() {
        return false;
    }

    @Override
    public String getKind() {
        return "오디오북";
    }
}