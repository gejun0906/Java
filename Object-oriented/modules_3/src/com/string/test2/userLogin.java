package com.string.test2;
import java.util.Scanner;

public class userLogin {
    public static void main(String[] args) {
        String rightUsername = "ZhangSan";
        String rightUserpassword = "123456";

        int count = 0;
        while (count <= 3){
            Scanner sz = new Scanner(System.in);
            System.out.println("用户名");
            String username = sz.nextLine();
            System.out.println("密码");
            String userpassword = sz.nextLine();

            if(username.equals(rightUsername) && userpassword.equals(rightUserpassword)){
                System.out.println("登录成功");
                break;
            }else{
                System.out.println("登录失败");
            }
            count++;
        }
    }
}
