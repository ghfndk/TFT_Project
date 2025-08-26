package com.itgroup;

import com.itgroup.bean.Iteams;
import com.itgroup.bean.Member;
import com.itgroup.dao.IteamsDao;
import com.itgroup.dao.MemberDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameManager {
    private MemberDao mdao =null;
    private IteamsDao idao =null;
    private Scanner scan = null ;

    public GameManager() {
        this.mdao = new MemberDao();
        this.idao = new IteamsDao();
        scan = new Scanner(System.in);
    }

    public void selectAll() {
        List<Member> members = mdao.selectAll();
        System.out.println("아이디\t 이름");
        for (Member bean :members){
            String id = bean.getId();
            String name = bean.getName();
            System.out.println(id+"\t"+name);
        }
    }

    public void characterPrice() {
        List<Member> members = mdao.characterPrice();
        System.out.println("캐릭터당\t 가격");
        for (Member bean : members){
            String name = bean.getName();
            int price = bean.getPrice();
            System.out.println(name+price);
        }
    }

    public void getOne() {
        System.out.println("찾고자 하는 캐릭터 정보 입력 : ");
        String findid = scan.next();
        Member someone = mdao.getMemberOne(findid);

        if (someone == null){
            System.out.println("찾고자 하는 캐릭터가 없습니다");
        }else {
            String id = someone.getId();
            String name = someone.getName();
            int price = someone.getPrice();
            String rolegroup = someone.getRolegroup();
            int dps = someone.getDps();
            int hip = someone.getHip();
            String skill = someone.getSkill();
            String message = id + "\t" + name + "\t" + price + "\t" + rolegroup + "\t" + dps + "\t" + hip + "\t" + skill;
            System.out.println(message);
        }

    }

    public void insertDate() {
       Member bean = new Member();
       int cnt = -1 ;

        System.out.println("id 입력 : ");
        String id = scan.next();

        System.out.println("이름 입력 : ");
        String name = scan.next();

        System.out.println("가격 입력 : ");
        int price = scan.nextInt();

        System.out.println("역할군 : ");
        String rolegroup = scan.next();

        System.out.println("dps : ");
        int dps = scan.nextInt();;

        System.out.println("체력 : ");
        int hip =scan.nextInt();

        System.out.println("스킬 이름 : ");
        String skill = scan.next();

        bean.setId(id);
        bean.setName(name);
        bean.setPrice(price);
        bean.setRolegroup(rolegroup);
        bean.setDps(dps);
        bean.setHip(hip);
        bean.setSkill(skill);

        cnt = mdao.insertDate(bean);

        if (cnt == -1){
            System.out.println("회원 가입 실패");
        }else if(cnt == 1){
            System.out.println("신규 캐릭터" + id + "생성 완료");
        }else{

        }


    }

    public void deleteDate() {
        System.out.println("id 입력 : ");
        String id = scan.next();

        int cnt = -1 ;
        cnt = mdao.deletData(id);

        if (cnt == -1){
            System.out.println("캐릭터 삭제 실패");
        } else if (cnt == 0) {
            System.out.println("캐릭터가 존재하지 않습니다");
        } else if (cnt > 0) {
            System.out.println("캐릭터 삭제 성공");
        }else {

        }
    }

    public void updateDate() {
        int cnt = -1 ;

        System.out.println("수정하고자하는 캐릭터 id 입력 : ");
        String updataid = scan.next();

        Member bean  = mdao.getMemberOne(updataid);

        System.out.println("가격 : ");
        int price = scan.nextInt();
        System.out.println("역할군 : ");
        String rolegroup = scan.next();
        System.out.println("dps : ");
        int dps = scan.nextInt();
        System.out.println("hip : ");
        int hip = scan.nextInt();
        System.out.println("스킬 이름 : ");
        String skill = scan.next();

        bean.setPrice(price);
        bean.setRolegroup(rolegroup);
        bean.setDps(dps);
        bean.setHip(hip);
        bean.setSkill(skill);

        cnt = mdao.updateDate(bean);

        if (cnt == -1 ){
            System.out.println("캐릭터 수정 실패");
        } else if (cnt == 1) {
            System.out.println("캐릭터 수정 성공");
        }else{

        }


    }

    public void selectAlliteams() {
        List<Iteams> iteamsList = idao.selectAlliteams();

        System.out.println("아이템 명\t효과");
        for (Iteams bean : iteamsList){
            String iteanname = bean.getIteamname();
            String effect = bean.getEffect();
            String message = iteanname + "\t" + effect ;
            System.out.println(message);
        }

    }

    public void selectperiodic() {
        List<Iteams> iteamsList = idao.selectAlliteams();

        System.out.println("아이템  \t 조합표");
        for (Iteams bean : iteamsList){
            if (bean.getPeriodic() != null){
                String periodic = bean.getPeriodic();
                String name = bean.getIteamname();
                String message =name + " \t " + periodic ;
                System.out.println(message);
            }else {

            }
        }
    }
}
