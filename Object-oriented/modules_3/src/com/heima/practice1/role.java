package com.heima.practice1;

import java.util.Random;

public class role {
     private String name;
     private int blood;

     public role(){}

    public role(String name, int blood){
         this.name = name;
         this.blood = blood;
    }

    public void setName(String name){
         this.name = name;
    }
    public String getName(){
         return name;
    }
    public void setBlood(int blood){
         this.blood = blood;
    }
    public int getBlood(){
         return blood;
    }

    public void attack(role Role){
        Random r = new Random();
        int hurt = r.nextInt(20) + 1;
        int remainBlood = Role.getBlood() - hurt;
        remainBlood = remainBlood < 0 ? 0 : remainBlood;
        Role.setBlood(remainBlood);

        System.out.println(this.getName() + "攻击了" + Role.getName() + "造成了" + hurt + "点伤害，"
                + Role.getName() + "剩下了" + remainBlood + "点血");
    }
}

