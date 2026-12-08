package com.ohgiraffers.section21.command.basic.home.start;

/* 버튼은 명령 하나를 받아, 누르면 그 명령의 execute()를 부른다. 이 파일은 고치지 않는다. */
public class Button {

    private Command command;

    public Button(Command command) {
        this.command = command;
    }

    public void press() {
        command.execute();
    }
}