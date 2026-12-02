package com.ohgiraffers.section09.facade.bookstore.start;

public class Book {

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

    public int getPrice() {
        return price;
    }

    public void reserve(int quantity) {
        stock = stock - quantity;
        System.out.println("재고 예약: " + title + " " + quantity + "권");
    }

    public void cancelReservation(int quantity) {
        stock = stock + quantity;
        System.out.println("예약 취소: " + title + " " + quantity + "권");
    }

    public void decreaseStock(int quantity) {
        stock = stock - quantity;
        System.out.println("남은 재고: " + title + " " + stock + "권");
    }
}