package com.ohgiraffers.section11.solid.basic.notice.start;

import java.util.ArrayList;
import java.util.List;

public class TargetSelector {

    public List<Member> selcet(List<Member> members) {
        List<Member> targets = new ArrayList<>();
        for (Member member : members) {
            if (member.isAgreed() && !member.isDormant()) {
                targets.add(member);
            }
        }
        return targets;
    }

}
