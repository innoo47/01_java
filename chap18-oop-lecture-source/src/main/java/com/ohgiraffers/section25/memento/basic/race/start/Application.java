package com.ohgiraffers.section25.memento.basic.race.start;

/* 저장하는 쪽이다. 이 파일은 고치지 않는다. */
public class Application {

    public static void main(String[] args) {

        Car car = new Car();
        Checkpoint checkpoint = car.save();

        car.race();
        car.race();
        car.show("두 번 달린 뒤");

        car.restore(checkpoint);
        car.show("되돌린 뒤");
    }
}