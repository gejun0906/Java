package com.io;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class IO_1 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos = new FileOutputStream("C:\\Users\\hange\\IdeaProjects\\IO_stream\\a.txt");
        //fos.write(97);
        //byte[] bytes= {97,98,99,100,101};
        //fos.write(bytes);
        //fos.write(bytes,1,2);

        String str = "abc";
        byte[] bytes1 = str.getBytes();
        fos.write(bytes1);

        String str1 = "\r\n";
        byte[] bytes2 = str1.getBytes();
        fos.write(bytes2);

        String str2 = "123";
        byte[] bytes3 = str2.getBytes();
        fos.write(bytes3);

        fos.close();
    }
}
