package com.github.jonaslara.FileAlghoritm;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * @author Jonas
 * FileHash
 */
public class FileHash implements FileHashInterface {

    // representação Hexadecimal
    @Override
    public byte[] calcularHash(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algoritmo);
        return messageDigest.digest(bytes);
    }

    @Override
    public String calcularHashHex(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException {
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

    @Override
    public String calcularHashBase64(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException {
        byte[] hashBytes = calcularHash(bytes, algoritmo);
        return Base64.getEncoder().encodeToString(hashBytes);
    }

}
