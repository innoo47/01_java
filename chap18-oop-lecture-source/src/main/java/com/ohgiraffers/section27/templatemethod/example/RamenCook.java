package com.ohgiraffers.section27.templatemethod.example;

public class RamenCook extends Cook {

    @Override
    protected void boil() {
        System.out.println("면을 4분 끓인다");
    }

    @Override
    protected void season() {
        System.out.println("수프를 넣는다");
    }
}