package com.ohgiraffers.section09.facade.basic.parcel.start;

/* 택배 한 개다. 물건 이름과 무게(kg)를 안다. */
public class Parcel {

    private String name;
    private int weight;

    public Parcel(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    // TODO 단계 3: 쓰는 곳이 없어진 getWeight를 지운다
    public int getWeight() {
        return weight;
    }

    // TODO 단계 1: 기본 3000원에, 5kg을 넘는 1kg마다 500원을 더한 배송비를 돌려주는 fee() 메소드를 만든다
    public int fee() {
        int fee = 3000;
        if (getWeight() > 5) {
            fee = fee + (getWeight() - 5) * 700;
        }
        return fee;
    }
}