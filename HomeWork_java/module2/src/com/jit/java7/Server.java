package com.jit.java7;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8888;
        String filePath = "received_messages.txt";

        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        PrintWriter fileOut = null;
        BufferedReader in = null;

        try {
            serverSocket = new ServerSocket(port);
            System.out.println("服务端已启动，等待客户端连接...");

            clientSocket = serverSocket.accept();
            System.out.println("客户端已连接：" + clientSocket.getInetAddress().getHostAddress());

            fileOut = new PrintWriter(new FileWriter(filePath), true);
            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String message;
            while ((message = in.readLine()) != null) {
                fileOut.println(message);
                System.out.println("已接收并写入文件：" + message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (fileOut != null) {
                fileOut.close();
            }
            if (clientSocket != null) {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
