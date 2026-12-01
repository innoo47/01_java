package com.ohgiraffers.section06.proxy.bookstore.solution;

public class LoggingCatalProxy implements BookCatalog {

    private BookCatalog target;

    public LoggingCatalProxy(BookCatalog target) {
        this.target = target;
    }

    @Override
    public Book findByTitle(String title) {
        System.out.println("조회 기록 : " + title);
        return target.findByTitle(title);
    }

    @Override
    public String removeBook(String title) {
        return target.removeBook(title);
    }
}
