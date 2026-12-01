package com.ohgiraffers.section06.proxy.basic.manual.start;

/* 설명서 프록시. 목록에는 이 객체를 담는다. */
public class ManualProxy implements Manual {

    private String product;
    private RealManual real;

    public ManualProxy(String product) {
        this.product = product;
        // TODO 단계 2: 아래 줄을 지운다
    }

    @Override
    public String read() {
        // TODO 단계 1: real이 null이면 그때 new RealManual(product)를 만드는 if를 넣는다
        if (real == null) {
            real = new RealManual(product);
        }
        return real.read();
    }
}