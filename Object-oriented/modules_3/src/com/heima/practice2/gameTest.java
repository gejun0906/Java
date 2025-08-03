package com.heima.practice2;

public class gameTest {
    public static void main(String[] args){
        role r1 = new role("zc",250,'男');
        role r2 = new role("zzw",250,'？');

        r1.roleShow();
        r2.roleShow();

        while (true){
            r1.attack(r2);
            if(r2.getBlood() == 0){
                System.out.println(r1.getName() + "K.O了" + r2.getName());
                break;
            }

            r2.attack(r1);
            if(r1.getBlood() == 0){
                System.out.println(r2.getName() + "K.O了" + r1.getName());
                break;
            }
        }
    }
}
