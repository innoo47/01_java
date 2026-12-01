package com.ohgiraffers.section06.proxy.bookstore.solution;

public interface BookCatalog {

    Book findByTitle(String title);

    String removeBook(String title);

}
