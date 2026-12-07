package com.ohgiraffers.section16.prototype.basic.character.start;

public class Application {

    public static void main(String[] args) {

        GameCharacter knight = new GameCharacter("기사", 30, 500, "검");
        knight.learn("방패 막기");
        knight.learn("돌진");
        knight.learn("도발");

        // TODO 단계 3: 아래 네 줄을 knight를 복사하는 줄과, 복사본의 무기를 창으로 바꾸는 줄로 바꾼다
        GameCharacter spearKnight = knight.copy();
        spearKnight.equip("창");

        knight.print();
        spearKnight.print();
    }
}