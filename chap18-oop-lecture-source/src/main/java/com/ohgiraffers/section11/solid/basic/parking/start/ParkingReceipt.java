package com.ohgiraffers.section11.solid.basic.parking.start;

/* 주차 요금 계산과 영수증 출력을 이 클래스 하나가 다 한다. */
public class ParkingReceipt {

    private FeeCalculator calculator = new FeeCalculator();

    public void print(String carNumber, int minutes) {
        // TODO 단계 3: 아래 요금 계산 네 줄 대신 FeeCalculator의 fee를 부른다
        int fee =  calculator.fee(minutes);
        System.out.println(carNumber + " 주차 " + minutes + "분");
        System.out.println("주차 요금: " + fee + "원");
    }
}