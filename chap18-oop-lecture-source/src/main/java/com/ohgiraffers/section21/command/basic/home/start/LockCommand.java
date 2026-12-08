package com.ohgiraffers.section21.command.basic.home.start;

/* 현관문 잠그기 명령이다. 이 파일은 고치지 않는다. */
public class LockCommand implements Command {

    private Home home;

    public LockCommand(Home home) {
        this.home = home;
    }

    @Override
    public void execute() {
        home.lockDoor();
    }
}