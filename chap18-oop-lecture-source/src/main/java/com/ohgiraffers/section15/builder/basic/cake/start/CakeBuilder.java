package com.ohgiraffers.section15.builder.basic.cake.start;

public class CakeBuilder {

    private String flavor;
    private int size;
    private String message = "없음";

    public CakeBuilder flavor(String flavor) {
        this.flavor = flavor;
        return this;
    }

    public CakeBuilder size(int size) {
        this.size = size;
        return this;
    }

    public CakeBuilder message(String message) {
        this.message = message;
        return this;
    }

    public Cake build() {
        // TODO 단계 1: flavor가 null이면 「맛을 고르지 않았다」 예외를 던지는 if를 더한다
        if (flavor == null) {
            throw new IllegalStateException("맛을 고르지 않았다");
        }
        // TODO 단계 2: size가 0 이하이면 「크기를 고르지 않았다」 예외를 던지는 if를 더한다
        if (size <= 0) {
            throw new IllegalStateException("크기를 고르지 않았다");
        }
        return new Cake(flavor, size, message);
    }
}