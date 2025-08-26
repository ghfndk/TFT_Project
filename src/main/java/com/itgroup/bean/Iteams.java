package com.itgroup.bean;

public class Iteams {
    private String iteamname ;
    private String effect ;
    private String periodic ;

    public Iteams() {
    }

    public Iteams(String iteamname, String effect, String periodic) {
        this.iteamname = iteamname;
        this.effect = effect;
        this.periodic = periodic;
    }

    @Override
    public String toString() {
        return "Iteams{" +
                "iteamname='" + iteamname + '\'' +
                ", effect='" + effect + '\'' +
                ", periodic='" + periodic + '\'' +
                '}';
    }

    public String getIteamname() {
        return iteamname;
    }

    public void setIteamname(String iteamname) {
        this.iteamname = iteamname;
    }

    public String getEffect() {
        return effect;
    }

    public void setEffect(String effect) {
        this.effect = effect;
    }

    public String getPeriodic() {
        return periodic;
    }

    public void setPeriodic(String periodic) {
        this.periodic = periodic;
    }
}
