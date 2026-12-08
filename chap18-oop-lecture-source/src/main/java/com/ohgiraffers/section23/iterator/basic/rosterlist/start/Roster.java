package com.ohgiraffers.section23.iterator.basic.rosterlist.start;

import java.util.ArrayList;
import java.util.List;

public class Roster {

    // TODO 단계 1: List 필드 studentList를 더하고, add에서 studentList에도 학생을 넣는다\
    private List<Student> studentList = new ArrayList<>();

    // TODO 단계 3: 배열 필드 students·count와, add 안의 배열에 넣는 두 줄을 지운다

    public void add(Student student) {
        studentList.add(student);
    }

    public StudentIterator iterator() {
        return new StudentIterator(studentList);
    }
}