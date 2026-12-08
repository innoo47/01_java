package com.ohgiraffers.section21.command.basic.editor.start;

public class Application {

    public static void main(String[] args) {

        /* 단어 세 개를 쓰는 명령을 History로 실행한다. */
        Editor editor = new Editor();
        History history = new History();

        history.run(new WriteCommand(editor, "봄"));
        history.run(new WriteCommand(editor, "날씨가"));
        history.run(new WriteCommand(editor, "맑다"));
        editor.show();

        // TODO 단계 4: 마지막 명령을 되돌리고 문서를 다시 보여 준다
        history.undo();
        editor.show();
    }
}