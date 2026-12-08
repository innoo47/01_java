package com.ohgiraffers.section23.iterator.basic.classroom.start;

import java.util.Iterator;
import java.util.List;

// TODO 단계 1: JDK의 Iterator<Student>를 구현한다고 적고, 두 메소드에 @Override를 붙인다
public class StudentIterator implements Iterator<Student> {

    private List<Student> students;
    private int position;

    public StudentIterator(List<Student> students) {
        this.students = students;
    }

    @Override
    public boolean hasNext() {
        return position < students.size();
    }

    @Override
    public Student next() {
        Student student = students.get(position);
        position = position + 1;
        return student;
    }
}