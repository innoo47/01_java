package com.ohgiraffers.section08.observer.basic.doorbell.start;

/* 카메라: 방문자 사진을 저장하고, 오늘 저장한 장 수를 센다. */
public class CameraListener implements BellListener {

    private int count = 0;

    @Override
    public void onRing(String visitor) {
        count++;
        System.out.println("카메라: " + visitor + " 사진 저장 (오늘 " + count + "장)");
    }
}