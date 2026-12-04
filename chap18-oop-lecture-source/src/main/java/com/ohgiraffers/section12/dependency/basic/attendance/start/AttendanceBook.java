package com.ohgiraffers.section12.dependency.basic.attendance.start;

/* 출석부는 이름만 쓰는데 Student를 받는다. 그래서 학생만 출석을 부를 수 있다. */
public class AttendanceBook {

    // TODO 단계 3: 매개변수 Student student를 Named person으로 바꾼다
    public void check(Named person) {
        System.out.println("출석: " + person.getName());
    }
}