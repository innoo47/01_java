package com.ohgiraffers.section27.templatemethod.example;

public class PastaCook extends Cook {

    @Override
    protected void boil() {
        System.out.println("면을 8분 삶는다");
    }

    @Override
    protected void season() {
        System.out.println("소스를 섞는다");
    }
}