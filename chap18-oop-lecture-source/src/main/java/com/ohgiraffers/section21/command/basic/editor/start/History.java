package com.ohgiraffers.section21.command.basic.editor.start;

import java.util.ArrayList;
import java.util.List;

/* 명령을 받아 실행하는 쪽이다. */
// TODO 단계 2: 실행한 명령을 담을 List<Command> 필드 done을 만들고, run에서 실행한 명령을 done에 넣는다
public class History {

    private List<Command> done = new ArrayList<>();

    public void run(Command command) {
        command.execute();
        done.add(command);
    }

    // TODO 단계 3: done의 마지막 명령을 꺼내 그 명령의 undo()를 부르는 undo() 메소드를 만든다
    public void undo() {
        Command last = done.remove(done.size() - 1);
        last.undo();
    }
}