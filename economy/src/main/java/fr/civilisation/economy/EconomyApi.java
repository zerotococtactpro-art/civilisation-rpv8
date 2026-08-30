package fr.civilisation.economy;

import java.util.UUID;

public final class EconomyApi {
    private final CivilisationEconomy plugin;
    private final EconomyDatabase db;

    public EconomyApi(CivilisationEconomy plugin, EconomyDatabase db) {
        this.plugin = plugin; this.db = db;
    }

    public double liquid(UUID u){return db.balance(u,"liquid");}
    public double bank(UUID u){return db.balance(u,"bank");}
    public double total(UUID u){return liquid(u)+bank(u);}

    public boolean giveLiquid(UUID u,double amount,String note){
        if(amount<=0) return false;
        double next=liquid(u)+amount;
        if(next>plugin.getConfig().getDouble("max-cash",1000000)) return false;
        db.set(u,"liquid",next); db.transaction(u,"LIQUID_CREDIT",amount,note); return true;
    }

    public boolean takeLiquid(UUID u,double amount,String note){
        if(amount<=0||liquid(u)<amount)return false;
        db.set(u,"liquid",liquid(u)-amount); db.transaction(u,"LIQUID_DEBIT",-amount,note); return true;
    }

    public boolean giveBank(UUID u,double amount,String note){
        if(amount<=0)return false;
        double next=bank(u)+amount;
        if(next>plugin.getConfig().getDouble("max-balance",999999999))return false;
        db.set(u,"bank",next); db.transaction(u,"BANK_CREDIT",amount,note); return true;
    }

    public boolean takeBank(UUID u,double amount,String note){
        if(amount<=0||bank(u)<amount)return false;
        db.set(u,"bank",bank(u)-amount); db.transaction(u,"BANK_DEBIT",-amount,note); return true;
    }

    public boolean deposit(UUID u,double amount){
        if(!takeLiquid(u,amount,"Dépôt bancaire")) return false;
        if(!giveBank(u,amount,"Dépôt bancaire")){
            giveLiquid(u,amount,"Annulation dépôt"); return false;
        }
        return true;
    }

    public boolean withdraw(UUID u,double amount){
        if(!takeBank(u,amount,"Retrait bancaire")) return false;
        if(!giveLiquid(u,amount,"Retrait bancaire")){
            giveBank(u,amount,"Annulation retrait"); return false;
        }
        return true;
    }
}
