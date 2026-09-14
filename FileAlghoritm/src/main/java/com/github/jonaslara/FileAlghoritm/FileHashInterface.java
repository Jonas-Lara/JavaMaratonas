package com.github.jonaslara.FileAlghoritm;

import java.security.NoSuchAlgorithmException;

public interface FileHashInterface {
    byte[] calcularHash(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException;
    String calcularHashHex(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException;
    String calcularHashBase64(byte[] bytes, String algoritmo) throws NoSuchAlgorithmException;
}