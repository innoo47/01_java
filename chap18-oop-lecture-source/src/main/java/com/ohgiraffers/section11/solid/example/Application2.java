package com.ohgiraffers.section11.solid.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 단일 책임 원칙(SRP)
         *     클래스 하나는 바뀌는 이유가 하나여야 한다.
         *     계산 규칙은 InvoiceCalculator만, 출력 모양은 InvoicePrinter만 고치면 된다.
         * */
        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoicePrinter printer = new InvoicePrinter();

        int total = calculator.total(10000, 5);
        printer.print(total);
    }
}