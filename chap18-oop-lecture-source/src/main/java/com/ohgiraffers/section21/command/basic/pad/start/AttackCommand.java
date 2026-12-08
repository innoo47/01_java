package com.ohgiraffers.section21.command.basic.pad.start;

public class AttackCommand implements Command {

    private Hero hero;

    public AttackCommand(Hero hero) {
        this.hero = hero;
    }

    @Override
    public void execute() {
        hero.attack();
    }
}
