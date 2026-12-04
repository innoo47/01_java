package com.ohgiraffers.section13.factorymethod.example;

public class Application2 {

    public static void main(String[] args) {

        /*
         * 팩토리 메소드 패턴: 어떤 클래스의 객체를 만들지를 하위 클래스(ForestFloor·CaveFloor)가 정하게 한다.
         *     아래 주석을 풀면 DungeonFloor is abstract; cannot be instantiated 컴파일 오류가 난다. 확인했으면 다시 주석으로 되돌린다.
         * */
        DungeonFloor forest = new ForestFloor();
        forest.enter();
        forest.respawn();

        DungeonFloor cave = new CaveFloor();
        cave.enter();
        cave.respawn();
        // DungeonFloor floor = new DungeonFloor();
    }
}