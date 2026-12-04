package com.ohgiraffers.section12.dependency.basic.printer.start;

public class Application {

    public static void main(String[] args) {

        // TODO 단계 1: 같은 패키지에 void print(String text) 하나를 가진 인터페이스 Printer를 만든다
        // TODO 단계 2: ConsolePrinter와 StarPrinter 선언 줄에 implements Printer를 붙인다
        // TODO 단계 4: ReportService에 넘기는 객체를 StarPrinter로 바꾼다
        ReportService service = new ReportService(new StarPrinter());
        service.report(120);
    }
}