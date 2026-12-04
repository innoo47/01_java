package com.ohgiraffers.section12.dependency.basic.attendance.start;

public class Application {

    public static void main(String[] args) {

        /* 출석부로 학생 두 명의 출석을 부른다. 선생님도 같은 출석부로 부르려 한다. */
        // TODO 단계 1: String getName() 하나를 가진 인터페이스 Named를 만든다
        // TODO 단계 5: 선생님 박선생(과목 수학)도 같은 출석부로 부른다
        AttendanceBook book = new AttendanceBook();
        book.check(new Student("홍길동", 90));
        book.check(new Student("신사임당", 85));
        book.check(new Teacher("박선생", "수학"));
    }
}