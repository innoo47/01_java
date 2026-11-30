package com.ohgiraffers.section06.proxy.basic.doorlock.start;

// TODO 단계 1: implements Door를 붙이고, Door 필드 target·String 필드 pin·두 값을 받는 생성자·target에게 그대로 넘기는 open(String input)을 만든다
public class PinDoorProxy implements Door {

    private Door target;
    private String pin;
    // TODO 단계 3: 틀린 횟수를 담는 int 필드 wrongCount를 만든다
    private int wrongCount = 0;

    public PinDoorProxy(Door target, String pin) {
        this.target = target;
        this.pin = pin;
    }

    // TODO 단계 4: open의 첫 줄에서 wrongCount가 3 이상이면 "잠김"을 돌려준다
    @Override
    public String open(String pin) {
        if (wrongCount >= 3) {
            return "잠김";
        }

        if(!this.pin.equals(pin)) {
            wrongCount++;
            return "번호 틀림";
        }

        return target.open(pin);
    }

    // TODO 단계 5: open에서 input이 pin과 다르면 wrongCount를 1 늘리고 "번호 틀림"을 돌려준다
}