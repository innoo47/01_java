package com.ohgiraffers.section11.solid.basic.parking.start;

public class Application {

    public static void main(String[] args) {

        /* 주차 영수증에 새 요구가 들어온다. 그 전에 ParkingReceipt가 바뀌는 이유를 센다. */
        // TODO 단계 2: 주차 시간(분)을 받아 요금을 돌려주는 FeeCalculator를 만든다
        // TODO 단계 4: FeeCalculator만 고쳐 하루 최대 요금을 10000원으로 한다
        ParkingReceipt receipt = new ParkingReceipt();
        receipt.print("12가 3456", 20);
        receipt.print("34나 5678", 70);
        receipt.print("56다 7890", 600);
    }
}