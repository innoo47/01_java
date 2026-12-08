package com.ohgiraffers.section21.command.basic.pad.start;

// TODO 단계 2: 명령을 담을 Command 필드 command와, command를 받는 setCommand(Command command)를 만든다
public class PadButton {

    private String name;
    private Command command;

    public PadButton(String name) {
        this.name = name;
    }

    public void setCommand(Command command) {
        this.command = command;
    }

    public void press() {
        System.out.println("[" + name + " 버튼]");
        // TODO 단계 4: 이 줄을 command.execute();로 바꾼다
        command.execute();
    }
}