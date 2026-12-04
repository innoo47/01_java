package com.ohgiraffers.section12.dependency.basic.printer.start;

/* 출력기를 안에서 직접 만든다. StarPrinter로 바꾸려면 이 클래스를 고쳐야 한다. */
public class ReportService {

    // TODO 단계 3: 필드 타입을 Printer로 바꾸고, 출력기를 생성자로 받는다(이어서 Application도 고친다)
    private Printer printer;

    public ReportService(Printer printer) {
        this.printer = printer;
    }

    public void report(int visitors) {
        printer.print("오늘 방문자 " + visitors + "명");
    }
}