package com.ohgiraffers.section13.factorymethod.basic.document.start;

public class Application {

    public static void main(String[] args) {

        /* 메모는 Document.memo로 만들고, 보고서는 아직 생성자에 종류 글자를 직접 넣어 만든다. */
        Document memo = Document.memo("회의 안건");
        // TODO 단계 2: 아래 두 줄의 new Document("…", …)를 Document.report(…)로 바꾼다
        Document third = Document.report("3분기 매출");
        Document fourth = Document.report("4분기 매출");

        System.out.println(memo.describe());
        System.out.println(third.describe());
        System.out.println(fourth.describe());
    }
}