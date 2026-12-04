package com.ohgiraffers.section11.solid.bookstore.solution;

public class Book implements Product {

    private String title;
    private int price;
    private int stock;

    public Book(String title, int price, int stock) {
        this.title = title;
        this.price = price;
        this.stock = stock;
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
        return stock >= quantity;
    }

    @Override
    public void sell(int quantity) {
        stock = stock - quantity;
        System.out.println("남은 재고: " + title + " " + stock);
    }

    @Override
    public boolean needsShipping() {
        return true;
    }

    @Override
    public String getKind() {
        return "종이책";
    }
}