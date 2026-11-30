package com.ohgiraffers.section06.proxy.basic.ledger.start;

public class TreasurerOnlyProxy implements Ledger{

    private Ledger target;
    private String role;

    public TreasurerOnlyProxy(Ledger target, String role){
        this.target = target;
        this.role = role;
    }

    @Override
    public int total() {
        return target.total();
    }

    @Override
    public String spend(String item, int amount) {
        if(!role.equals("총무")){
            return "거부";
        }
        return target.spend(item, amount);
    }
}
