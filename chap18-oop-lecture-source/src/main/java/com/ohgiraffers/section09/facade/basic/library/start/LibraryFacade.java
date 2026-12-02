package com.ohgiraffers.section09.facade.basic.library.start;

/* 파사드: 대출·반납·회원 가입 절차를 모두 이 클래스가 부른다. */
public class LibraryFacade {

    private BookShelf bookShelf = new BookShelf();
    private LateFeeChecker lateFeeChecker = new LateFeeChecker();
    // TODO 단계 4: 아래 필드 두 줄과 joinMember 메소드를 지운다


    public void borrow(String title) {
        bookShelf.lend(title);
    }

    public void giveBack(String title) {
        lateFeeChecker.check(title);
        bookShelf.receive(title);
    }


}