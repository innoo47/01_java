package com.ohgiraffers.section21.command.basic.editor.start;

/* 쓰기 명령: 실행하면 편집기에 단어 하나를 쓴다. */
public class WriteCommand implements Command {

    private Editor editor;
    private String word;

    public WriteCommand(Editor editor, String word) {
        this.editor = editor;
        this.word = word;
    }

    @Override
    public void execute() {
        editor.write(word);
    }

    @Override
    public void undo() {
        editor.eraseLast();
    }
}