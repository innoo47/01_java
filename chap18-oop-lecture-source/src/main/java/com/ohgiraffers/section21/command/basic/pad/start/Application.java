package com.ohgiraffers.section21.command.basic.pad.start;

public class Application {

    public static void main(String[] args) {

        /* 게임 패드 버튼 두 개를 만들었지만, 아직 버튼에 명령을 끼우지 않았다. */
        // TODO 단계 1: JumpCommand와 같은 모양으로 용사에게 공격을 시키는 AttackCommand 클래스를 만든다
        Hero hero = new Hero();
        PadButton buttonA = new PadButton("A");
        PadButton buttonB = new PadButton("B");
        // TODO 단계 3: A 버튼에는 점프 명령을, B 버튼에는 공격 명령을 끼운다
        buttonA.setCommand(new JumpCommand(hero));
        buttonB.setCommand(new AttackCommand(hero));

        buttonA.press();
        buttonB.press();
    }
}