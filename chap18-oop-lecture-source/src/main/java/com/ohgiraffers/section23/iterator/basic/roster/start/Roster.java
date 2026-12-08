package com.ohgiraffers.section23.iterator.basic.roster.start;

public class Roster {

    private Student[] students = new Student[10];
    private int count;

    public void add(Student student) {
        students[count] = student;
        count = count + 1;
    }

    // TODO 단계 2: 순회 객체 StudentIterator를 만들어 돌려주는 iterator 메소드를 만든다
    public StudentIterator iterator() {
        return new StudentIterator(students, count);
    }

    // TODO 단계 4: 다른 클래스가 안쪽 배열을 받지 못하게 아래 두 메소드를 지운다

}