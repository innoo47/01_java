package com.ohgiraffers.section23.iterator.basic.roster.start;

public class StudentIterator {

    private Student[] students;
    private int count;
    private int position;

    public StudentIterator(Student[] students, int count) {
        this.students = students;
        this.count = count;
    }

    // TODO 단계 1: 꺼낼 학생이 남았는지 돌려주는 hasNext와, 학생 한 명을 꺼내고 position을 1 늘리는 next를 만든다
    public boolean hasNext() {
        return position < count;
    }

    public Student next() {
        Student student = students[position];
        position = position + 1;
        return student;
    }
}