package com.ohgiraffers.section12.dependency.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 인터페이스 분리 원칙(ISP)
         *     쓰는 쪽이 쓰지 않는 메소드에 묶이지 않게 인터페이스를 작게 나눈다.
         *     로봇은 Workable만 구현하므로 eat()이 아예 없다.
         * */
        Human human = new Human();
        Robot robot = new Robot();

        human.work();
        human.eat();
        robot.work();
    }
}