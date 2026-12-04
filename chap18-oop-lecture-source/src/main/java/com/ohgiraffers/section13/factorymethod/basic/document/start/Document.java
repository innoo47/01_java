package com.ohgiraffers.section13.factorymethod.basic.document.start;

/* 문서 앱의 문서다. 종류(메모·보고서)와 제목을 가진다. */
public class Document {

    private String kind;
    private String title;

    // TODO 단계 3: 다른 클래스에서 new 하지 못하게 생성자를 private으로 바꾼다
    private Document(String kind, String title) {
        this.kind = kind;
        this.title = title;
    }

    /* 메모를 만들어 돌려주는 정적 팩토리 메소드다. 종류 글자 "메모"는 이 클래스 안에만 적는다. */
    public static Document memo(String title) {
        return new Document("메모", title);
    }

    // TODO 단계 1: memo와 같은 모양으로 보고서를 만들어 돌려주는 static 메소드 report(String title)를 만든다
    public static Document report(String title) {
        return new Document("보고서", title);
    }

    public String describe() {
        return "[" + kind + "] " + title;
    }
}