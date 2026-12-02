package com.ohgiraffers.section09.facade.basic.library.start;

public class Application {

    public static void main(String[] args) {

        /* 대출·반납과 회원 가입을 모두 LibraryFacade 하나로 부른다. */
        LibraryFacade library = new LibraryFacade();
        // TODO 단계 2: 이 줄 아래에 MemberFacade 객체 member를 만드는 줄을 넣는다
        MemberFacade member = new MemberFacade();

        // TODO 단계 3: 아래 joinMember 줄을 member.join을 부르는 줄로 바꾼다
        member.join("윤봉길");
        library.borrow("자바 설계 입문");
        library.giveBack("자바 설계 입문");
    }
}