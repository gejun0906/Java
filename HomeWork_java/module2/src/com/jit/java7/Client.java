package com.jit.java7;

import java.io.*;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String serverIP = "127.0.0.1";
        int serverPort = 8888;

        Socket socket = null;
        BufferedReader keyboard = null;
        PrintWriter out = null;

        try {
            socket = new Socket(serverIP, serverPort);
            keyboard = new BufferedReader(new InputStreamReader(System.in));
            out = new PrintWriter(socket.getOutputStream(), true);

            String message;
            System.out.println("请输入要发送的消息（输入886结束）：");

            while (true) {
                message = keyboard.readLine();

                if ("886".equals(message)) {
                    System.out.println("发送结束！");
                    break;
                }

                out.println(message);
                System.out.println("已发送：" + message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (keyboard != null) {
                try {
                    keyboard.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (out != null) {
                out.close();
            }
            if (socket != null) {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
