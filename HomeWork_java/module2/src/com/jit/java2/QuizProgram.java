package com.jit.java2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class QuizProgram {

    public static void main(String[] args) {
        BufferedReader reader = null;
        Scanner scanner = new Scanner(System.in);
        String filePath = "C:\\Users\\hange\\IdeaProjects\\HomeWork_java\\" +
                "module2\\src\\com\\jit\\java2\\question.txt";
        int score = 0;

        int questionNumber = 1;
        try {
            reader = new BufferedReader(new FileReader(filePath));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains("********************")) {
                    System.out.println("输入选择的答案（A、B、C、D）：");
                    String userAnswer = scanner.nextLine().trim().toUpperCase();
                    String correctAnswer = reader.readLine().trim().toUpperCase();

                    if (userAnswer.equals(correctAnswer)) {
                        score++;
                        System.out.println("回答正确！");
                    } else {
                        System.out.println("回答错误，正确答案是：" + correctAnswer);
                    }
                    questionNumber++;
                } else {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("发生错误：" + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("关闭文件时发生错误：" + e.getMessage());
                }
            }
        }

        System.out.println("用户得分：" + score + "/" + questionNumber);
    }
}