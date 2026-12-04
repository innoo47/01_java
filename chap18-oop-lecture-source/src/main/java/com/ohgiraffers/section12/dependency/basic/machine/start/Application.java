package com.ohgiraffers.section12.dependency.basic.machine.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 1: 같은 패키지에 print, scan, fax를 하나씩 가진 인터페이스 Printable, Scannable, Faxable을 만든다
        // TODO 단계 4: OfficeMachine이 세 인터페이스를 직접 구현하게 바꾸고, 아래 office 변수 타입을 OfficeMachine으로 바꾼다
        // TODO 단계 5: 쓰지 않게 된 Machine.java를 지운다
        OfficeMachine office = new OfficeMachine();
        Printable simple = new SimplePrinter();

        office.print("회의록");
        office.scan("회의록");
        simple.print("회의록");

    }
}