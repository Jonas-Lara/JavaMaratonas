package com.github.jonaslara.FileAlghoritm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;


public class FileHashTest {

    private static Path tempDir;
    private static Path fileA;
    private static Path fileB;
    private static Path fileC;

    @BeforeAll 
    public static void setup() throws IOException{
        tempDir = Files.createTempDirectory("files.test");
        fileA = tempDir.resolve("fileA.txt");
        fileB = tempDir.resolve("fileB.txt");
        fileC = tempDir.resolve("fileC.txt");

        byte[] content = new String("senha: 1234").getBytes();
        byte[] contentDiff = new String("senha: 12345").getBytes();

        Files.write(fileA, content);
        Files.write(fileB, content);
        Files.write(fileC, contentDiff);
    }

    @AfterAll
    public static void reset() throws IOException {
        Files.deleteIfExists(fileA);
        Files.deleteIfExists(fileB);
        Files.deleteIfExists(fileC);
        Files.deleteIfExists(tempDir);
    }


    @Test
    public void deveCompararHash() throws IOException, NoSuchAlgorithmException {
        FileHash fileHash = new FileHash();
        String algoritmo = "SHA-256";

        byte[] bytesA = Files.readAllBytes(fileA);
        byte[] bytesB = Files.readAllBytes(fileB);
        byte[] bytesC = Files.readAllBytes(fileC);

        String hashHexA = fileHash.calcularHashHex(bytesA, algoritmo);
        String hashHexB = fileHash.calcularHashHex(bytesB, algoritmo);
        String hashHexC = fileHash.calcularHashHex(bytesC, algoritmo);

        System.out.println("hashA: " + hashHexA);
        System.out.println("hashB: " + hashHexB);
        System.out.println("hashC: " + hashHexC);
      
        assertNotNull(hashHexA);
        assertEquals(hashHexA, hashHexC, "Arquivos com conteúdos idênticos devem gerar o mesmo hash Hex");
        assertNotEquals(hashHexB, hashHexC, "Arquivos com conteúdos Diferentes devem gerar o mesmo hash Hex");
    }


}
