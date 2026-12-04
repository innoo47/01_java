package com.ohgiraffers.section13.factorymethod.example;

public class Application1 {

    public static void main(String[] args) {

        /* 팩토리 메소드를 쓰기 전: IfDungeon이 층 이름을 if로 확인해서 몬스터를 만든다. 같은 if가 두 곳에 있다. */
        IfDungeon dungeon = new IfDungeon();
        dungeon.enter("숲");
        dungeon.respawn("숲");
        dungeon.enter("동굴");
        dungeon.respawn("동굴");
    }
}