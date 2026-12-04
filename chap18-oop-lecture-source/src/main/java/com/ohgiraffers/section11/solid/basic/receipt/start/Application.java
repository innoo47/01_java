package com.ohgiraffers.section11.solid.basic.receipt.start;

public class Application {

    public static void main(String[] args) {

        /* 영수증과 화면이 같은 합계 계산을 따로 한다. 새 규칙(합계 40000원 이상이면 1000원 할인)을 한 곳에서만 고치게 하려 한다. */
        // TODO 단계 1: 가격 배열을 받아 합계를 돌려주는 TotalCalculator를 만든다
        // TODO 단계 4: TotalCalculator만 고쳐 합계가 40000원 이상이면 1000원을 뺀다
        int[] prices = {16000, 28000};

        new Receipt().print(prices);
        new Screen().show(prices);
    }
}