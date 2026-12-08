package com.ohgiraffers.section27.templatemethod.example;

/* 상위 클래스: 요리 순서는 템플릿 메소드 cook()이 정하고, 다른 두 단계는 하위 클래스가 채운다. */
public abstract class Cook {

    public final void cook() {
        System.out.println("물을 끓인다");
        boil();
        season();
        System.out.println("그릇에 담는다");
    }

    protected abstract void boil();

    protected abstract void season();
}