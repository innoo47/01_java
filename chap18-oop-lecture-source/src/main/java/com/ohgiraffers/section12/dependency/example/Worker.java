package com.ohgiraffers.section12.dependency.example;

/* 일하기와 밥 먹기를 한 인터페이스에 모았다. 구현하는 클래스는 두 메소드를 모두 가져야 한다. */
public interface Worker {

    void work();

    void eat();
}