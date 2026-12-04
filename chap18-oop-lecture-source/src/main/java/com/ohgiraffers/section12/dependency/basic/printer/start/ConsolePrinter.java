package com.ohgiraffers.section12.dependency.basic.printer.start;

public class ConsolePrinter implements Printer {

    @Override
    public void print(String text) {
        System.out.println(text);
    }
}