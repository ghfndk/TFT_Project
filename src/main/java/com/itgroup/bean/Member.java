package com.itgroup.bean;

public class Member {
    private String id ;
    private String name ;
    private int price ;
    private String rolegroup ;
    private int dps ;
    private int hip ;
    private String skill ;

    public Member() {
    }

    public Member(String id, String name, int price, String rolegroup, int dps, int hip, String skill) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rolegroup = rolegroup;
        this.dps = dps;
        this.hip = hip;
        this.skill = skill;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", rolegroup='" + rolegroup + '\'' +
                ", dps=" + dps +
                ", hip=" + hip +
                ", skill='" + skill + '\'' +
                '}';
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getRolegroup() {
        return rolegroup;
    }

    public void setRolegroup(String rolegroup) {
        this.rolegroup = rolegroup;
    }

    public int getDps() {
        return dps;
    }

    public void setDps(int dps) {
        this.dps = dps;
    }

    public int getHip() {
        return hip;
    }

    public void setHip(int hip) {
        this.hip = hip;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }
}
