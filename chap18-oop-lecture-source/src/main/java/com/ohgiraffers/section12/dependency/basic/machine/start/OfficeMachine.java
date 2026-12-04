package com.ohgiraffers.section12.dependency.basic.machine.start;

public class OfficeMachine implements Printable, Scannable, Faxable {

    @Override
    public void print(String document) {
        System.out.println("복합기 인쇄: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("복합기 스캔: " + document);
    }

    @Override
    public void fax(String document) {
        System.out.println("복합기 팩스: " + document);
    }
}