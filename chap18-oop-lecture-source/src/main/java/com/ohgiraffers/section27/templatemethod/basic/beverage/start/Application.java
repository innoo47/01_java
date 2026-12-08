package com.ohgiraffers.section27.templatemethod.basic.beverage.start;

public class Application {

    public static void main(String[] args) {

        /* 커피에만 설탕을 넣는 단계를 더한다. 녹차는 그대로 둔다. */
        System.out.println("[커피]");
        new Coffee().make();

        System.out.println("[녹차]");
        new GreenTea().make();
    }
}