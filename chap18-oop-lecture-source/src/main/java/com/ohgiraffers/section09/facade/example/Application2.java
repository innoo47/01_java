package com.ohgiraffers.section09.facade.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 파사드 패턴
         *     여러 객체를 정해진 순서로 부르는 일을 클래스 하나(파사드)에 모으고, 부르는 쪽에는 단순한 입구 하나만 준다.
         *     기기를 켜는 순서가 바뀌어도 HomeFacade만 고치고, 이 실행 클래스는 고치지 않는다.
         * */
        HomeFacade home = new HomeFacade();
        home.comeHome();
    }
}