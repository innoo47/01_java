package com.ohgiraffers.section12.dependency.basic.machine.start;

/* 인쇄만 하는 프린터인데 Machine을 구현하려고 스캔과 팩스까지 만들었다. */
public class SimplePrinter implements Printable {

    // TODO 단계 3: Machine 대신 Printable만 구현하게 바꾸고, scan과 fax를 지운다(이어서 Application도 고친다)
    @Override
    public void print(String document) {
        System.out.println("간단 프린터 인쇄: " + document);
    }


}