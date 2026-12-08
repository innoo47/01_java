package com.ohgiraffers.section21.command.basic.editor.start;

public interface Command {

    void execute();

    // TODO 단계 1: 한 일을 되돌리는 메소드 void undo();를 더한다
    void undo();

}