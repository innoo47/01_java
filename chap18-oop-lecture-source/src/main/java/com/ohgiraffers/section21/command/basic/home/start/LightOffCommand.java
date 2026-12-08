package com.ohgiraffers.section21.command.basic.home.start;

/* 조명 끄기 명령이다. 이 파일은 고치지 않는다. */
public class LightOffCommand implements Command {

    private Home home;

    public LightOffCommand(Home home) {
        this.home = home;
    }

    @Override
    public void execute() {
        home.lightOff();
    }
}