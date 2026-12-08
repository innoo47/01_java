package com.ohgiraffers.section25.memento.basic.draft.start;

public class Application {

    public static void main(String[] args) {

        /* 임시 저장을 할 때마다 Draft 변수가 하나씩 늘어난다. */
        // TODO 단계 1: Draft를 목록에 모아 두는 DraftBox 클래스를 만든다
        Editor editor = new Editor();
        DraftBox box = new DraftBox();
        // TODO 단계 2: 변수 first·second 대신 DraftBox에 임시 저장을 넣고, 되돌릴 때 0번 임시 저장을 꺼낸다
        editor.type("봄이");
        box.add(editor.save());
        editor.type(" 왔다.");
        box.add(editor.save());
        editor.type(" 꽃이 핀다.");
        editor.show("지금 글");

        // TODO 단계 3: 되돌릴 임시 저장을 1번으로 바꾼다
        editor.restore(box.get(1));
        editor.show("되돌린 글");
    }
}