package com.ohgiraffers.section11.solid.basic.receipt.start;

public class Receipt {

    public void print(int[] prices) {
        // TODO 단계 2: 아래 합계 계산 네 줄(int sum = 0;부터 반복문을 닫는 }까지) 대신 TotalCalculator의 total을 부른다
        int sum = new TotalCalculator().total(prices);
        System.out.println("영수증 합계: " + sum);
    }
}