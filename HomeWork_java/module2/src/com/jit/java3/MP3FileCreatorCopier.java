package com.jit.java3;
import java.io.*;

public class MP3FileCreatorCopier {
    public static void main(String[] args) {
        String sourcePath = "d:/歌曲.mp3";
        String destinationPath = "e:/歌曲.mp3";

        File sourceFile = new File(sourcePath);
        File destinationFile = new File(destinationPath);

        if (!sourceFile.exists()) {
            try {
                System.out.println("创建文件：" + sourcePath);
                boolean isFileCreated = sourceFile.createNewFile();
                if (isFileCreated) {
                    System.out.println("文件创建成功，开始复制文件...");

                    copyFileWithBufferedStreams(sourcePath, destinationPath);
                } else {
                    System.out.println("文件创建失败！");
                }
            } catch (IOException e) {
                System.out.println("发生错误：" + e.getMessage());
            }
        } else {
            System.out.println("文件已存在，开始复制文件...");
            copyFileWithBufferedStreams(sourcePath, destinationPath);
        }
    }

    private static void copyFileWithBufferedStreams(String sourcePath, String destinationPath) {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourcePath));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destinationPath))) {

            byte[] buffer = new byte[1024];
            int length;
            
            while ((length = bis.read(buffer)) > 0) {
                bos.write(buffer, 0, length);
            }

            System.out.println("文件复制成功，目标路径：" + destinationPath);

        } catch (FileNotFoundException e) {
            System.out.println("文件未找到：" + e.getMessage());
        } catch (IOException e) {
            System.out.println("发生错误：" + e.getMessage());
        }
    }
}