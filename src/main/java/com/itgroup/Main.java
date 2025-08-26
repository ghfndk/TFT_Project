package com.itgroup;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        GameManager manager = new GameManager();

        while (true) {
            System.out.println("시스템 선택");
            System.out.println("0:종료, 1:전체 캐릭터 조회, 2:캐릭터 상세정보, 3:캐릭터 가격 ,4:신규 캐릭터 등록 5:캐릭터 삭제 6:캐릭터 업데이트");
            System.out.println("7 :아이템 조회 , 8 : 아이템 조합표");
            int menu = scan.nextInt();
            switch (menu) {
                case 0:
                    System.out.println("프로그램 종료");
                    System.exit(0);
                    break;
                case 1:
                    manager.selectAll();
                    break;
                case 2:
                    manager.getOne();
                    break;
                case 3:
                    manager.characterPrice();
                    break;
                case 4:
                    manager.insertDate();
                    break;
                case 5:
                    manager.deleteDate();
                    break;
                case 6:
                    manager.updateDate();
                    break;
                case 7:
                    manager.selectAlliteams();
                    break;
                case 8:
                    manager.selectperiodic();
                    break;

            }
        }
    }
}
