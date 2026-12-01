package com.ohgiraffers.section06.proxy.basic.manual.start;

import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        /* 설명서 세 권을 목록에 담고, 냉장고 설명서만 읽는다. */
        List<Manual> manuals = new ArrayList<>();
        manuals.add(new ManualProxy("냉장고"));
        manuals.add(new ManualProxy("전자레인지"));
        manuals.add(new ManualProxy("청소기"));

        System.out.println("설명서 목록: " + manuals.size() + "권");
        System.out.println(manuals.get(0).read());
        System.out.println("불러온 횟수: " + RealManual.getLoadCount());
        // TODO 단계 3: 청소기 설명서(manuals.get(2))를 읽고, 불러온 횟수를 다시 출력한다
        System.out.println(manuals.get(2).read());
        System.out.println("불러온 횟수 : " + RealManual.getLoadCount());
    }
}