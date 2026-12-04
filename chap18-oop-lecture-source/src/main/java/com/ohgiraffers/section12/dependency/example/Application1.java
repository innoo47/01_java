package com.ohgiraffers.section12.dependency.example;

public class Application1 {

    public static void main(String[] args) {

        /* 큰 인터페이스 Worker 때문에 로봇이 쓰지 않는 eat()까지 구현했고, 부르면 예외가 난다. */
        Worker human = new HumanWorker();
        Worker robot = new RobotWorker();

        human.work();
        robot.work();
        try {
            robot.eat();
        } catch (UnsupportedOperationException e) {
            System.out.println("로봇: 밥 먹기 실패 (" + e.getMessage() + ")");
        }
    }
}