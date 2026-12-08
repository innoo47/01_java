package com.ohgiraffers.section23.iterator.basic.classroom.start;

public class Application {

    public static void main(String[] args) {

        Roster roster = new Roster();
        roster.add(new Student("김만덕", 90));
        roster.add(new Student("정약용", 75));
        roster.add(new Student("김유신", 82));

        // TODO 단계 3: 아래 while 반복을 향상된 for로 바꾼다
        for (Student student : roster) {
            System.out.println(student.describe());
        }
    }
}