package com.ohgiraffers.section22.interpreter.example;

public class Application2 {

    public static void main(String[] args) {

        /* 인터프리터 패턴: 식 1 + 2 * 3을 객체로 조립하고, 맨 위 객체에게 값을 묻는다. */
        Expression expression = new Plus(new Num(1), new Times(new Num(2), new Num(3)));
        System.out.println("1 + 2 * 3 = " + expression.evaluate());
    }
}