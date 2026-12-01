package com.ohgiraffers.section07.decorator.basic.taxi.start;

public class Application {

    public static void main(String[] args) {

        /* 택시 기본 요금에 심야 할증(20%)과 통행료(2000원)를 더한다. 어느 쪽을 먼저 감싸는지에 따라 요금이 달라지는지 본다. */
        // TODO 단계 1: Fare를 구현하고 감싼 요금에 20%를 더하는(* 120 / 100) NightSurcharge를 만든다
        // TODO 단계 2: Fare를 구현하고 감싼 요금에 2000원을 더하는 TollFee를 만든다
        Fare base = new BaseFare();
        System.out.println("기본 요금: " + base.amount());

        // TODO 단계 3: 할증을 먼저 감싸고 그 결과를 다시 통행료로 감싸 "할증 먼저: " 줄을 출력한다
        Fare surchargeFirst = new TollFee(new NightSurcharge(new BaseFare()));
        System.out.println("할증 먼저: " + surchargeFirst.amount());
        // TODO 단계 4: 통행료를 먼저 감싸고 그 결과를 다시 할증으로 감싸 "통행료 먼저: " 줄을 출력한다
        Fare tollFirst = new NightSurcharge(new TollFee(new BaseFare()));
        System.out.println("통행료 먼저: " + tollFirst.amount());
    }
}