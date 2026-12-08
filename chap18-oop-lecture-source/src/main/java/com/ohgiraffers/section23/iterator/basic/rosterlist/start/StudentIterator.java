package com.ohgiraffers.section23.iterator.basic.rosterlist.start;

import java.util.List;

public class StudentIterator {

    // TODO 단계 2: 필드·생성자·hasNext·next가 배열 대신 List<Student>를 쓰게 바꾸고, Roster의 iterator 줄도 함께 고친다
    private List<Student> students;
    private int position;

    public StudentIterator(List<Student> students) {
        this.students = students;
    }

    public boolean hasNext() {
        return position < students.size();
    }

    public Student next() {
        Student student = students.get(position);
        position = position + 1;
        return student;
    }
}