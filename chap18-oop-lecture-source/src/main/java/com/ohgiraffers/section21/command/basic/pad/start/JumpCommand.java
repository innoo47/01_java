package com.ohgiraffers.section21.command.basic.pad.start;

/* 점프 명령: 실행하면 용사에게 점프를 시킨다. 이 파일은 고치지 않는다. */
public class JumpCommand implements Command {

    private Hero hero;

    public JumpCommand(Hero hero) {
        this.hero = hero;
    }

    @Override
    public void execute() {
        hero.jump();
    }
}