package com.ohgiraffers.section18.composite.basic.orgchart.start;

/* 직원 한 사람이다. 이 파일은 그대로 쓴다. */
public class Employee implements Unit {

    private String name;

    public Employee(String name) {
        this.name = name;
    }

    @Override
    public int count() {
        return 1;
    }

    /* indent는 이름 앞에 붙일 들여쓰기 칸이다. */
    @Override
    public void print(String indent) {
        System.out.println(indent + name);
    }
}