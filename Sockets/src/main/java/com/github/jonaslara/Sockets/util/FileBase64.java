package com.github.jonaslara.Sockets.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;

public class FileBase64 {

    public static String getBase64(String path) throws IOException {
        Path pathTofile = Paths.get(path);
        byte[] bytes = Files.readAllBytes(pathTofile);    
        String base64 = Base64.getEncoder().encodeToString(bytes);
        return  base64;
    }
   
    public static String getBase64(byte[] bytes) {
        String base64 = Base64.getEncoder().encodeToString(bytes);
        return  base64;
    }

    public static void saveBase64ToFile(String base64, String outputPath) throws IOException {
        byte[] decodedBytes = Base64.getDecoder().decode(base64);
        Files.write(Paths.get(outputPath), decodedBytes);
    }

    public static void saveBase64ToFile(String base64, Path outputPath) throws IOException {
        byte[] decodedBytes = Base64.getDecoder().decode(base64);
        Files.write(outputPath, decodedBytes);
    }

}
