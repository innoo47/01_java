package com.ohgiraffers.section18.composite.basic.orgchart.start;

import java.util.ArrayList;
import java.util.List;

// TODO 단계 2: Unit을 구현한다고 적고, count와 print를 만든다
public class Team implements Unit {

    // TODO 단계 1: 팀 이름 name과 구성원 목록 members 필드, 이름을 받는 생성자, 구성원을 더하는 add 메소드를 만든다
    private String name;
    private List<Unit> members = new ArrayList<>();

    public Team(String name) {
        this.name = name;
    }

    public void add(Unit member) {
        members.add(member);
    }

    @Override
    public int count() {
        int total = 0;
        for (Unit member : members) {
            total = total + member.count();
        }
        return total;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "[" + name + "]");
        for (Unit member : members) {
            member.print(indent + " ");
        }
    }
}