package com.ohgiraffers.section12.dependency.example;

public class Application4 {

    public static void main(String[] args) {

        /*
         * 의존 역전 원칙(DIP)
         *     구체 클래스가 아니라 인터페이스에 의존하고, 실제 객체는 생성자로 넘겨받는다.
         *     Notifier를 고치지 않고 넘기는 객체만 바꿔 문자로 보낸다.
         * */
        Notifier notifier = new Notifier(new SmsSender());
        notifier.notice("안녕하세요");
    }
}