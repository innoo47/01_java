package com.ohgiraffers.section17.bridge.basic.speaker.start;

// 이 파일은 고치지 않는다.
public class SmartRemote extends BasicRemote {

    public SmartRemote(Device device) {
        super(device);
    }

    public String reserve(int minutes) {
        return minutes + "분 뒤 " + on();
    }
}