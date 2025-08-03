package com.jit.java6;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Receiver {
    public static void main(String[] args) {
        int port = 8888;

        DatagramSocket socket = null;

        try {
            socket = new DatagramSocket(port);
            System.out.println("接收端已启动，等待接收数据...");

            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

            while (true) {
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                String senderIP = packet.getAddress().getHostAddress();
                int senderPort = packet.getPort();

                System.out.println("收到来自 " + senderIP + ":" + senderPort + " 的消息：" + message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (socket != null) {
                socket.close();
            }
        }
    }
}
