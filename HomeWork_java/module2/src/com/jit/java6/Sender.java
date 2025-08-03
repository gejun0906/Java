package com.jit.java6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Sender {
    public static void main(String[] args) {
        String receiverIP = "127.0.0.1";
        int receiverPort = 8888;

        DatagramSocket socket = null;
        BufferedReader keyboard = null;

        try {
            socket = new DatagramSocket();
            keyboard = new BufferedReader(new InputStreamReader(System.in));

            String message;
            System.out.println("请输入要发送的消息（输入886结束）：");

            while (true) {
                message = keyboard.readLine();

                if ("886".equals(message)) {
                    System.out.println("发送结束！");
                    break;
                }

                byte[] data = message.getBytes();

                DatagramPacket packet = new DatagramPacket(data, data.length, InetAddress.getByName(receiverIP), receiverPort);

                socket.send(packet);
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
            if (socket != null) {
                socket.close();
            }
        }
    }
}
