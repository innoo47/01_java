package com.ohgiraffers.section12.dependency.basic.attendance.start;

public class Teacher implements Named {

    // TODO 단계 4: 선언 줄에 implements Named를 붙이고, getName 위에 @Override를 단다
    private String name;
    private String subject;

    public Teacher(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }
}