package com.ohgiraffers.section12.dependency.bookstore.complete;

public class EBook implements Product {

    private String title;
    private int price;

    public EBook(String title, int price) {
        this.title = title;
        this.price = price;
    }

    @Override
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
}
