package com.assemble.tset3;

import java.util.ArrayList;

public class userTset {
    public static void main(String[] args) {
        ArrayList<users> list = new ArrayList<>();

        users u1 = new users("jit001", "zc", "1234abc");
        users u2 = new users("jit002", "zzw", "1234def");

        list.add(u1);
        list.add(u2);

        int index = getIndex(list, "jit001");

    }
    public static int getIndex(ArrayList<users> list, String id){
        for (int i = 0; i < list.size(); i++) {
            users u = list.get(i);
            String uid = u.getId();
            if(uid.equals(id)){
                return i;
            }
        }
        return -1;
    }
}
