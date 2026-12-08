package com.ohgiraffers.section21.command.basic.home.start;

public class Application {

    public static void main(String[] args) {

        /* 외출 버튼에는 지금 조명 끄기 명령 하나만 끼워져 있다. */
        // TODO 단계 1: 명령 여러 개를 목록에 모아 두고 차례로 실행하는 MacroCommand 클래스를 만든다
        Home home = new Home();
        Command lightOff = new LightOffCommand(home);
        Command lock = new LockCommand(home);
        // TODO 단계 2: MacroCommand 객체 goOut을 만들고 lightOff와 lock을 차례로 담는다
        MacroCommand goOut = new MacroCommand();
        goOut.add(lightOff);
        goOut.add(lock);

        // TODO 단계 3: 외출 버튼에 lightOff 대신 goOut을 끼운다
        Button goOutButton = new Button(goOut);
        System.out.println("[외출 버튼]");
        goOutButton.press();
    }
}