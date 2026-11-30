package com.ohgiraffers.section06.proxy.basic.doorlock.start;

public class Application {

    public static void main(String[] args) {

        /* 현관문에 비밀번호 여섯 번을 차례로 넣는다. 맞는 번호는 1234다. */
        Door door = new FrontDoor();
        // TODO 단계 2: door 대신 new PinDoorProxy(door, "1234")를 넘긴다
        Door entrance = new PinDoorProxy(door, "1234");

        System.out.println("1회: " + entrance.open("0000"));
        System.out.println("2회: " + entrance.open("1234"));
        System.out.println("3회: " + entrance.open("1111"));
        System.out.println("4회: " + entrance.open("2222"));
        System.out.println("5회: " + entrance.open("3333"));
        System.out.println("6회: " + entrance.open("1234"));
    }
}