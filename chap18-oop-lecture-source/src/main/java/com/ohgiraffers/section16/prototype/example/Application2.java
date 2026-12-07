package com.ohgiraffers.section16.prototype.example;

public class Application2 {

    public static void main(String[] args) {

        /* 프로토타입 패턴: 이미 만든 객체를 복사해서 새 객체를 만든다. 복사본은 제목만 바꾸고 질문 하나를 더한다. */
        Survey base = new Survey("만족도 조사");
        base.addQuestion("서비스에 만족하셨나요?");
        base.addQuestion("다시 이용하시겠어요?");

        Survey march = base.copy();
        march.changeTitle("3월 만족도 조사");
        march.addQuestion("3월 행사는 어땠나요?");

        base.print();
        march.print();
    }
}