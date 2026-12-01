package com.ohgiraffers.section06.proxy.bookstore.solution;

public class AdminOnlyCatalogProxy implements BookCatalog {

    private BookCatalog target;
    private String role;

    public AdminOnlyCatalogProxy(BookCatalog target, String role) {
        this.target = target;
        this.role = role;
    }

    @Override
    public Book findByTitle(String title) {
        return target.findByTitle(title);
    }

    @Override
    public String removeBook(String title) {
        if (!role.equals("관리자")) {
            return "거부";
        }
        return target.removeBook(title);
    }
}
