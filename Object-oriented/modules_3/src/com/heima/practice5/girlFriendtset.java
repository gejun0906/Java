package com.heima.practice5;

public class girlFriendtset {
    public static void main(String[] args) {
        girlFriends[] arr = new girlFriends[4];

        girlFriends gf1 = new girlFriends("*", 18, '!', "**");
        girlFriends gf2 = new girlFriends("**", 19, '?', "--");
        girlFriends gf3= new girlFriends("***", 20, '|', "++");
        girlFriends gf4 = new girlFriends("****", 21, '@', "//");

        arr[0] = gf1;
        arr[1] = gf2;
        arr[2] = gf3;
        arr[3] = gf4;

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            girlFriends girlfriends = arr[i];
            sum = sum + girlfriends.getAge();
        }

        int avg = sum / arr.length;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            girlFriends girlfriends = arr[i];
            if(girlfriends.getAge() < avg){
                count++;
                System.out.println(girlfriends.getName() + girlfriends.getAge() +
                        girlfriends.getGender() + girlfriends.getHobby());
            }
        }
        System.out.println(count);
    }
}
