package com.ohgiraffers.section16.prototype.example;

public class Application1 {

    public static void main(String[] args) {

        /* 프로토타입을 쓰기 전: Application1이 원본의 질문을 getter로 꺼내 새 설문 양식에 하나씩 다시 넣는다. */
        PlainSurvey base = new PlainSurvey("만족도 조사");
        base.addQuestion("서비스에 만족하셨나요?");
        base.addQuestion("다시 이용하시겠어요?");

        PlainSurvey march = new PlainSurvey("3월 만족도 조사");
        for (String question : base.getQuestions()) {
            march.addQuestion(question);
        }
        march.addQuestion("3월 행사는 어땠나요?");

        base.print();
        march.print();
    }
}