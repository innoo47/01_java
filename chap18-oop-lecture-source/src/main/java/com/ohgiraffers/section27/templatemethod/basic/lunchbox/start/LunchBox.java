package com.ohgiraffers.section27.templatemethod.basic.lunchbox.start;

/* 도시락 싸는 순서는 이 클래스가 정한다. 반찬 단계만 하위 클래스가 채운다. 이 파일은 고치지 않는다. */
public abstract class LunchBox {

    public final void pack() {
        System.out.println("밥을 담는다");
        addSide();
        System.out.println("뚜껑을 닫는다");
    }

    protected abstract void addSide();
}