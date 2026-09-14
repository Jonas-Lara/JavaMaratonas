package com.github.jonaslara.Sockets.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class FileHash {
    
    public static byte[] calcularHash(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algoritmo);
        return messageDigest.digest(bytes);
    }


    public static String calcularHashHex(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException {
        byte[] hashBytes = calcularHash(bytes, algoritmo);
        StringBuilder hexString = new StringBuilder();
        
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0'); // Garante o padding de dois dígitos
            }
            hexString.append(hex);
        }
        
        return hexString.toString();
    }

    public String calcularHashBase64(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException {
        byte[] hashBytes = calcularHash(bytes, algoritmo);
        return Base64.getEncoder().encodeToString(hashBytes);
    }
}
