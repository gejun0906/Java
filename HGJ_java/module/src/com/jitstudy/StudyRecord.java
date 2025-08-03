package com.jitstudy;

//IF-ELSE
//import java.util.Scanner;
//
//public class StudyRecord {
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//        int man = sz.nextInt();
//        if(man > 10){
//            System.out.println("****");
//        }
//    }
//}

//import java.util.Scanner;
//public class StudyRecord {
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//        int score = sz.nextInt();
//
//        if(score > 0 && score <100){
//            if(score >= 90){
//                System.out.println("***");
//            }else if(score > 80 && score < 90){
//                System.out.println("***");
//            }else if(score > 70 && score <80){
//                System.out.println("***");
//            }else{
//                System.out.println("***");
//            }
//        }else{
//            System.out.println("***");
//        }
//    }
//}

//SWITCH
//public class StudyRecord {
//    public static void main(String[] args){
//        String noodles = "***";
//        switch (noodles){
//            case "*":
//                System.out.println("*");
//                break;
//            case "**":
//                System.out.println("**");
//                break;
//            case "***":
//                System.out.println("***");
//                break;
//            default:
//                System.out.println("****");
//                break;
//        }
//    }
//}              case 1 -> System.out.println( );

//FOR
//public class StudyRecord{
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//
//        System.out.println("开始");
//        int start = sz.nextInt();
//        System.out.println("结束");
//        int end = sz.nextInt();
//        int count = 0;
//
//        for(int i = start; i <= end; i++){
//            if(i % 3 ==0 && i % 5 == 0){
//                count++;
//            }
//        }
//        System.out.println(count);
//    }
//}

//WHILE
//public class StudyRecord {
//    public static void main(String[] args){
//        int count = 0;
//        double i = 0.1;
//
//        while (i < 8844430){
//            i *= 2;
//            count++;
//        }
//        System.out.println(count);
//    }
//}

//回文数
//public class StudyRecord {
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//        int x = sz.nextInt();
//        int num = 0;
//        int temp = x;
//
//        while (x != 0){
//            int ge = x % 10;
//            x = x / 10;
//            num = num*10 + ge;
//        }
//        System.out.println(num == temp);
//    }
//}

//除法(只用加减)
//public class StudyRecord {
//    public static void main(String[] args){
//        int dividend = 100;
//        int divid = 10;
//        int count = 0;
//
//        while (dividend >= divid){
//            dividend -= divid;
//            count++;
//        }
//        System.out.println("商为" + count);
//        System.out.println("余数为" + dividend);
//    }
//}

//DO-WHILE
//do{
//
//}while(判断)
//continue 结束本次循环进入下次循环
//break 结束整个循环

//逢7过
//public class StudyRecord {
//    public static void main(String[] args){
//        int start = 1;
//        int end = 100;
//
//        for(int i = start; i <= 100; i++){
//            if(i % 10 ==7 || i / 10 % 10 ==7 || i % 7 == 0){
//                continue;
//            }
//            System.out.println(i);
//        }
//    }
//}

//平方根
//public class StudyRecord {
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//        int num = sz.nextInt();
//
//       for(int i =0; i < num; i++){
//           if(i * i == num){
//               System.out.println(i);
//               break;
//           } else if (i * i > num) {
//               System.out.println(i - 1);
//               break;
//           }
//       }
//    }
//}

//质数
//public class StudyRecord {
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//        int num = sz.nextInt();
//
//        if(num <= 1){
//            System.out.println(num + "不是");
//        }else{
//            for(int i = 2; i < Math.sqrt(num); i++){
//                if(num %i == 0){
//                    System.out.println(num + "不是");
//                    break;
//                }else if(num % i != 0){
//                    System.out.println(num + "是");
//                    break;
//                }
//            }
//        }
//    }
//}

//猜数字
//import java.util.Random;
//
//public class StudyRecord {
//    public static void main(String[] args){
//        Random r = new Random();
//        //int num = r.nextInt(100); //0~99
//        int num = r.nextInt(100) + 1; //1~100
//        Scanner sz = new Scanner(System.in);
//        int count = 0;
//
//        while (true){
//            System.out.println("输入数字");
//            int guess = sz.nextInt();
//
//            if(guess > num){
//                System.out.println("大了");
//            }else if(guess < num){
//                System.out.println("小了");
//            }else{
//                System.out.println("猜中了");
//                break;
//            }
//            count++;
//            if(count == 3){
//                System.out.println(num);
//                break;
//            }
//        }
//    }
//}

//数组
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5};
//        int sum = 0;
//
//        for(int i = 0; i < arr.length; i++){
//            System.out.println(arr[i]);
//            sum = sum + arr[i];
//        }
//        System.out.println(sum);
//    }
//}

//动态     int[] arr = new arr[3];

//最值
//public class StudyRecord {
//    public static main(String[] args){
//        int[] arr ={33,5,22,44,55};
//        int max = arr[0];
//
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i] > max){
//                max = arr[i];
//            }
//            System.out.println(max);
//        }
//    }
//}

//import java.util.Random;
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr = new int[10];
//        Random r = new Random();
//
//        for(int i = 0; i < arr.length; i++){
//            int num = r.nextInt(100) + 1;
//            arr[i] = num;
//        }
//
//        int sum = 0;
//        for(int i = 0; i < arr.length; i++){
//            sum = sum + arr[i];
//        }
//        System.out.println(sum);
//        System.out.println(sum / arr.length);
//
//        int count = 0;
//        for(int i = 0; i < arr.length; i++){
//            if(arr[i] < sum / arr.length){
//                count++;
//            }
//            System.out.println(count);
//        }
//    }
//}

//交换数据
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr ={1,2,3,4,5};
//
//        for(int i = 0, j = arr.length - 1; j > i; i++, j--) {
//            int temp = arr[i];
//            arr[i] = arr[j];
//            arr[j] = temp;
//        }
//        for(int i = 0; i < arr.length; i++){
//            System.out.print(arr[i] + " ");
//        }
//    }
//}

//打乱数据
//import java.util.Random;
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr ={1,2,3,4,5};
//        Random r = new Random();
//
//        for(int i = 0; i < arr.length; i++){
//            int ran =r.nextInt(arr.length);
//            int temp = arr[i];
//            arr[i] = arr[ran];
//            arr[ran] = temp;
//        }
//        for(int i = 0; i < arr.length; i++){
//           System.out.print(arr[i] + " ");
//        }
//    }
//}

//方法 ：程序最小执行单元
//public class StudyRecord {
//    public static void main(String[] args){
//        playGame();
//        getSum(10,20);
//    }
//
//    public static void playGame(){
//        System.out.println("***");
//    }
//
//    public static void getSum(int num1, int num2){
//        int sum = num1 + num2;
//        System.out.println(sum);
//    }
//
//}

//public class StudyRecord {
//    public static void main(String[] args){
//        int sum1 = getSum(10,20,30);
//        int sum2 = getSum(20,30,20);
//        int sum = sum1 + sum2;
//        System.out.println(sum);
//    }
//
//    public static int getSum(int num1, int num2, int num3){
//        int result = num1 + num2 + num3;
//        return result;
//    }
//}

//重载  同一个类，方法相同，形参不同

//复制数组
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr ={1,2,3,4,5,6,7,8,9};
//
//        int[] newarr = copyOfRange(arr, 3, 7);
//        for (int i = 0; i < newarr.length; i++){
//            System.out.print(newarr[i] + " ");
//        }
//    }
//    public static int[] copyOfRange(int[] arr, int from, int to){
//        int[] copy = new int[to - from];
//        for(int i = from; i < to; i++){
//            copy[i - from] = arr[i];
//        }
//        return copy;
//    }
//}

//方法值传递

//练习
//买飞机票
//import java.util.Scanner;
//
//public class StudyRecord {
//    public static void main(String[] args){
//        Scanner sz = new Scanner(System.in);
//
//        System.out.println("原价");
//        int ticket = sz.nextInt();
//        System.out.println("月份");
//        int month = sz.nextInt();
//        System.out.println("类型");
//        int seat = sz.nextInt();
//        int price = 0;
//
//        if(month >= 5 && month <= 10){
//             price = money(ticket, seat, 0.9, 0.85);
//        }else if((month >= 11 && month <= 12)||(month >= 1 && month <= 4)){
//             price = money(ticket, seat, 0.8, 0.75);
//        }else{
//            System.out.println("输入错误");
//        }
//
//        System.out.println(price);
//    }
//    public static int money(int ticket, int seat, double v0, double v1){
//        if(seat == 0){
//            ticket = (int)(ticket * v0);
//        }else if(seat == 1){
//            ticket =(int)(ticket * v1);
//        }else{
//            System.out.println("输入错误");
//        }
//        return ticket;
//    }
//}

//找质数
//public class StudyRecord {
//    public static void main(String[] args){
//        int count = 0;
//        for(int i = 101; i <= 200; i++){
//            if(isPrime(i)){
//                count++;
//                System.out.print(i + " ");
//            }
//        }
//        System.out.println( );
//        System.out.println(count);
//    }
//    public static boolean isPrime(int i){
//        if(i % 2 == 0){
//            return false;
//        }
//        for(int j = 3; j <= Math.sqrt(i); j += 2){
//            if(i % j == 0){
//                return false;
//            }
//        }
//        return true;
//    }
//}

//验证码
//import java.util.Random;
//public class StudyRecord {
//    public static void main(String[] args){
//        char[] chs = new char[52];
//
//        for(int i = 0; i < chs.length; i++){
//            if(i < 26){
//                chs[i] = (char)(97 + i);
//            }else {
//                chs[i] = (char)(65 + i - 26);
//            }
//        }
//        Random r = new Random();
//        String result = " ";
//        for(int i = 0; i < 4; i++){
//            int index = r.nextInt(chs.length);
//            result = result + chs[index];
//        }
//        int num = r.nextInt(10);
//
//        result = result + num;
//        System.out.println(result);
//    }
//}

//评委打分
//import java.util.Scanner;
//
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] scoreArr = getScores();
//        int max = getMax(scoreArr);
//        int min = getMin(scoreArr);
//        int sum = getSum(scoreArr);
//        int avg = (sum - max - min) / (scoreArr.length - 2);
//        System.out.println("得分：" + avg);
//
//    }
//
//    public static int getMax(int[] scoreArr){
//        int max = scoreArr[0];
//        for(int i = 0; i < scoreArr.length; i++){
//            if(scoreArr[i] > max){
//                max = scoreArr[i];
//            }
//        }
//        return max;
//    }
//
//    public static int getMin(int[] scoreArr){
//        int min = scoreArr[0];
//        for(int i = 0; i < scoreArr.length; i++){
//            if(scoreArr[i] < min){
//                min = scoreArr[i];
//            }
//        }
//        return min;
//    }
//    public static int[] getScores(){
//        Scanner sz = new Scanner(System.in);
//        int[] scores = new int[6];
//
//        for(int i = 0; i < scores.length; ){
//            System.out.println("评分");
//            int score = sz.nextInt();
//            if(score > 0 && score <= 100){
//                scores[i] = score;
//                i++;   //是，存。不是，不存
//            }
//        }
//        return scores;
//    }
//
//    public static int getSum(int[] scoreArr){
//        int s = 0;
//        for(int i = 0; i < scoreArr.length; i++){
//            s = s + scoreArr[i];
//        }
//        return s;
//    }
//}

//加密解密
//import java.util.Scanner;
//
//public class StudyRecord {
//    public static void main(String[] args) {
//        Scanner sz = new Scanner(System.in);
//        System.out.println("输入密码");
//        int num = sz.nextInt();
//        int temp = num;
//        int count = 0;
//
//        while (num != 0) {
//            num = num / 10;
//            count++;
//        }
//        int[] arr = new int[count];
//        int index = arr.length - 1;
//        while (temp != 0) {
//            int ge = temp % 10;
//            temp = temp /10;
//            arr[index] = ge;
//            index--;
//        }
//
//        for(int i = 0; i < arr.length; i++){
//            arr[i] = arr[i] + 5;
//            arr[i] = arr[i] % 10;
//        }
//        for(int i = 0, j = arr.length - 1; i < j; i++, j--){
//            int flag = arr[i];
//            arr[i] = arr[j];
//            arr[j] = flag;
//        }
//        int result = 0;
//        for (int i = 0; i < arr.length; i++) {
//            result = result *10 + arr[i];
//        }
//        String formattedNumber = String.format("%04d", result);
//        System.out.println(formattedNumber);
//
//    }
//}
//public class StudyRecord {
//    public static void main(String[] args) {
//        String res = "";
//        int num = 1235;
//        while (num != 0) {
//            int temp = num % 10;
//            temp = temp + 5;
//            temp = temp % 10;
//            res += String.format("%d", temp);
//            num = num / 10;
//        }
//
//        System.out.println(res);
//    }
//}

//抽奖
//import java.util.Random;
//
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr ={2,588,888,1000,10000};
//        int[] newArr = new int[arr.length];
//        Random r = new Random();
//
//        for(int i = 0; i < arr.length; ){
//            int index = r.nextInt(arr.length);
//            int prize = arr[index];
//            if( !cheak(newArr,prize)){
//                newArr[i] = prize;
//                i++;
//            }
//        }
//        for (int i = 0; i < newArr.length; i++) {
//            System.out.println(newArr[i]);
//        }
//    }
//    public static boolean cheak(int[] arr, int prize){
//        for(int i = 0; i < arr.length;){
//            if(arr[i] == prize){
//                return true;
//            }
//        }
//        return false;
//    }
//}

//public class StudyRecord {
//    public static void main(String[] args){
//        Random r = new Random();
//        int[] arr ={2,588,888,1000,10000};
//        for(int i = 0; i < arr.length; i++){
//            int index = r.nextInt(arr.length);
//            int temp = arr[i];
//            arr[i] = arr[index];
//            arr[index] = temp;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//    }
//}

//双色球
//import java.util.Random;
//import java.util.Scanner;
//
//public class StudyRecord {
//    public static void main(String[] args){
//        int[] arr = getArr();
//        int[] userInput = userArr();
//        int redCount = 0;
//        int blueCount = 0;
//
//        for (int i = 0; i < 6; i++) {
//            int redNum = userInput[i];
//            for(int j = 0; j < 6; j++){
//                if(redNum == arr[j]){
//                    redCount++;
//                    break;
//                }
//            }
//        }
//        if(userInput[6] == arr[6]){
//            blueCount = 1;
//        }
//
//        if(redCount == 6 && blueCount == 1){
//            System.out.println("中1000万");
//        }else if(redCount == 6 && blueCount == 0){
//            System.out.println("中500万");
//        }else if((redCount == 5 && blueCount == 1) || (redCount == 5 && blueCount == 0)){
//            System.out.println("中3000");
//        }else if((redCount == 4 && blueCount == 1) || (redCount == 4 && blueCount == 0)){
//            System.out.println("中1000");
//        }else if((redCount == 3 && blueCount == 1) || (redCount == 2 && blueCount == 1)){
//            System.out.println("中10");
//        }else if((redCount == 1 && blueCount == 1) || (redCount == 1 && blueCount == 0)){
//            System.out.println("中5");
//        }else{
//            System.out.println("谢谢参加");
//        }
//    }
//
//    public static int[] getArr(){
//        int[] arr = new int[7];
//        Random r = new Random();
//        for (int i = 0; i < 6;) {
//            int redNum = r.nextInt(33) + 1;
//            if( !cheak(arr,redNum) ){
//                arr[i] = redNum;
//                i++;
//            }
//        }
//        int blueNum = r.nextInt(16) + 1;
//        arr[6] = blueNum;
//        return arr;
//    }
//
//    public static boolean cheak(int[] arr, int num){
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i] == num){
//                return true;
//            }
//        }
//        return false;
//    }
//
//    public static int[] userArr(){
//        int[] arr = new int[7];
//        Scanner sz = new Scanner(System.in);
//
//        for (int i = 0; i < 6; ) {
//            System.out.println("输入第" + i + "个号码：");
//            int redNum = sz.nextInt();
//            if(redNum >= 1 && redNum <= 33){
//                if(!cheak(arr,redNum)){
//                    arr[i] = redNum;
//                    i++;
//                }else {
//                    System.out.println("输入错误");
//
//                }
//            }else {
//                System.out.println("输入超出范围");
//            }
//        }
//        while (true){
//            int blueNum = sz.nextInt();
//            if(blueNum >= 1 && blueNum <= 16){
//                arr[6] = blueNum;
//                break;
//            }else {
//                System.out.println("输入错误");
//            }
//        }
//        return arr;
//    }
//}

//二维数组
//public class StudyRecord {
//    public static void main(String[] args){
//        int[][] arr = {              //[][]二维 一维
//                {1,2,3},
//                {4,5,6,7,8}
//        };
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.print(arr[i][j] + " ");
//            }
//        }
//        int[][] arr ={
//                {22,66,44},
//                {77,33,88},
//                {25,45,65},
//                {11,66,99}
//        };
//        int yearSum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            int[] quarterArr = arr[i];
//            int sum = getSum(quarterArr);
//            System.out.println(sum);
//            yearSum = yearSum + sum;
//        }
//        System.out.println(yearSum);
//    }
//    public static int getSum(int[] arr){
//        int sum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            sum = sum + arr[i];
//        }
//        return sum;
//    }
//}