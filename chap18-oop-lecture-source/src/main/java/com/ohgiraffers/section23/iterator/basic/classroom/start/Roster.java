package com.ohgiraffers.section23.iterator.basic.classroom.start;

import java.util.ArrayList;
import java.util.List;

// TODO 단계 2: JDK의 Iterable<Student>를 구현한다고 적고, iterator 메소드에 @Override를 붙인다
public class Roster implements Iterable<Student> {

    private List<Student> studentList = new ArrayList<>();

    public void add(Student student) {
        studentList.add(student);
    }

    @Override
    public StudentIterator iterator() {
        return new StudentIterator(studentList);
    }
}