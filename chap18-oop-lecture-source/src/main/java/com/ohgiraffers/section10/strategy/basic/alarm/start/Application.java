package com.ohgiraffers.section10.strategy.basic.alarm.start;

public class Application {

    public static void main(String[] args) {

        /* 보내는 방법을 글자로 고른다. 방법이 늘면 AlarmService의 if를 고쳐야 한다. */
        AlarmService alarm = new AlarmService();

        // TODO 단계 2: setChannel 두 줄을 setSender로 바꾼다
        alarm.setSender(new SmsSender());
        alarm.remind("보고서 제출");

        alarm.setSender(new EmailSender());
        alarm.remind("회의 준비");

        // TODO 단계 4: MessageSender를 구현하고 「카카오톡: 」 뒤에 글을 붙여 출력하는 KakaoSender 클래스를 만든다
        // TODO 단계 5: 이 줄 아래에 KakaoSender로 바꿔 끼우는 줄을 넣는다
        alarm.setSender(new KakaoSender());
        // TODO 단계 6: 그 아래에 「운동하기」 알림을 보내는 줄을 넣는다
        alarm.remind("운동하기");
    }
}