package com.ohgiraffers.section10.strategy.basic.battle.start;

public class Application {

    public static void main(String[] args) {

        /* 용사가 다섯 턴 동안 칼로만 공격한다. */
        Hero hero = new Hero(10, new SwordAttack());
        // TODO 단계 1: 공격력의 3배 피해를 주는 불 마법을 람다로 적은 AttackStrategy 변수 fire를 이 줄 아래에 만든다
        AttackStrategy fire = power -> power * 3;

        for (int turn = 1; turn <= 5; turn++) {
            // TODO 단계 3: 3번째 턴이면 fire로 바꿔 끼우는 if 문을 이 줄 아래에 넣는다
            if (turn == 3) {
                hero.setAttack(fire);
            }
            // TODO 단계 2: 5번째 턴이면 new SwordAttack()으로 돌리는 if 문을 이 줄 아래에 넣는다
            if (turn == 5) {
                hero.setAttack(new SwordAttack());
            }
            System.out.println(turn + "턴 피해: " + hero.attack());
        }
    }
}