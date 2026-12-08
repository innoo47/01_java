package com.ohgiraffers.section25.memento.basic.draft.start;

import java.util.ArrayList;
import java.util.List;

public class DraftBox {

    private List<Draft> drafts = new ArrayList<>();

    public void add(Draft draft) {
        drafts.add(draft);
    }

    public Draft get(int index) {
        return drafts.get(index);
    }
}
