package com.ohgiraffers.section13.factorymethod.basic.transport.start;

/* 운송 수단이다. 상자 하나를 어떻게 나르는지 문장으로 돌려준다. 이 파일은 고치지 않는다. */
public interface Transport {

    String move(String item);
}