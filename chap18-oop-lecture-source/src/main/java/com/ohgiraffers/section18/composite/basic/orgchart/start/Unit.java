package com.ohgiraffers.section18.composite.basic.orgchart.start;

/* 조직도의 한 칸이다. 사람과 팀이 함께 구현한다. 이 파일은 그대로 쓴다. */
public interface Unit {

    int count();

    void print(String indent);
}