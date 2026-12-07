package com.ohgiraffers.section16.prototype.basic.character.start;

import java.util.ArrayList;
import java.util.List;

/* 게임 캐릭터다. 직업·레벨·체력·무기와 배운 기술 목록을 가진다. */
public class GameCharacter {

    private String job;
    private int level;
    private int hp;
    private String weapon;
    private List<String> skills = new ArrayList<>();

    public GameCharacter(String job, int level, int hp, String weapon) {
        this.job = job;
        this.level = level;
        this.hp = hp;
        this.weapon = weapon;
    }

    // TODO 단계 1: 이 아래에 같은 클래스의 객체를 받아 필드를 복사하는 private 복사 생성자를 만든다
    private GameCharacter(GameCharacter other) {
        this.job = other.job;
        this.level = other.level;
        this.hp = other.hp;
        this.weapon = other.weapon;
        this.skills = new ArrayList<>(other.skills);
    }
    // TODO 단계 2: 그 아래에 복사 생성자로 새 객체를 돌려주는 public GameCharacter copy() 메소드를 만든다
    public GameCharacter copy() {
        return new GameCharacter(this);
    }

    public void learn(String skill) {
        skills.add(skill);
    }

    public void equip(String weapon) {
        this.weapon = weapon;
    }

    public void print() {
        System.out.println(job + " Lv." + level + " HP " + hp + " | 무기: " + weapon + " | 기술 " + skills.size() + "개");
    }
}