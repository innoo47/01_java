package com.ohgiraffers.section25.memento.basic.race.start;

/* 레이싱 게임의 차다. 저장과 되돌리기를 Checkpoint로 스스로 한다. */
// TODO 단계 1: 부딪힌 정도를 담는 int 필드 damage를 0으로 두고, race()에서 damage를 25씩 늘린다
public class Car {

    private int lap = 1;
    private int fuel = 100;
    private int damage = 0;

    public void race() {
        lap = lap + 1;
        fuel = fuel - 30;
        damage = damage + 25;
    }

    // TODO 단계 3: 출력 끝에 ", 손상 " + damage를 더한다
    public void show(String label) {
        System.out.println(label + ": " + lap + "바퀴, 연료 " + fuel + ", 손상 " + damage);
    }

    // TODO 단계 2: Checkpoint에 damage를 담고, restore에서 damage도 되돌린다
    public Checkpoint save() {
        return new Checkpoint(lap, fuel, damage);
    }

    public void restore(Checkpoint checkpoint) {
        lap = checkpoint.getLap();
        fuel = checkpoint.getFuel();
        damage = checkpoint.getDamage();
    }
}