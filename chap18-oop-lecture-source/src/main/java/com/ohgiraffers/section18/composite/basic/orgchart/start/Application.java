package com.ohgiraffers.section18.composite.basic.orgchart.start;

public class Application {

    public static void main(String[] args) {

        Employee ceo = new Employee("한대표");
        Employee kim = new Employee("김개발");
        Employee lee = new Employee("이개발");
        Employee park = new Employee("박디자인");

        // TODO 단계 3: 개발팀·디자인팀·회사 팀을 만들고 구성원을 add로 넣는다
        Team devTeam = new Team("개발팀");
        devTeam.add(kim);
        devTeam.add(lee);

        Team designTeam = new Team("디자인팀");
        designTeam.add(park);

        Team company = new Team("회사");
        company.add(ceo);
        company.add(devTeam);
        company.add(designTeam);

        // TODO 단계 4: 아래 다섯 줄을 회사 팀 하나의 print와 count로 바꾼다
        company.print("");
        System.out.println("전체 인원: " + company.count());
    }
}