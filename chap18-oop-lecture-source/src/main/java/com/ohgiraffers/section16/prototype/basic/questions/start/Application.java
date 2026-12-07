package com.ohgiraffers.section16.prototype.basic.questions.start;

public class Application {

    public static void main(String[] args) {

        Survey base = new Survey("만족도 조사");
        base.addQuestion("서비스에 만족하셨나요?");
        base.addQuestion("다시 이용하시겠어요?");

        Survey march = base.copy();
        march.changeTitle("3월 만족도 조사");
        march.addQuestion("3월 행사는 어땠나요?");

        base.print();
        march.print();
        System.out.println("같은 목록인가: " + base.sharesQuestionsWith(march));
        // TODO 단계 3: 이 줄 아래에 원본 base에 질문 하나를 더하는 줄을 넣는다
        base.addQuestion("직원은 친절했나요?");
        // TODO 단계 4: 그 아래에 복사본 march를 다시 출력하는 줄을 넣는다
        march.print();
    }
}