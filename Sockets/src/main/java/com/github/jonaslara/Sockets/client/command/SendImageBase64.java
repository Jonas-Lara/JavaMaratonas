package com.github.jonaslara.Sockets.client.command;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

import com.github.jonaslara.Sockets.client.ClientConnection;
import com.github.jonaslara.Sockets.model.MessageFactory;
import com.github.jonaslara.Sockets.model.MessageImage;
import com.github.jonaslara.Sockets.util.FileBase64;
import com.github.jonaslara.Sockets.util.FileHash;

public class SendImageBase64 implements Command {

    private final ClientConnection connection;
    private final Scanner scanner;

    public SendImageBase64(ClientConnection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }


    @Override
    public void execute() {
        System.out.println("=== Enviar base64 de imagem ==== ");
        System.out.println("digite o caminho da imagem: ");
        try {
            Path pathToFile = Paths.get(scanner.nextLine());
            byte[] data = Files.readAllBytes(pathToFile);
            String base64 = FileBase64.getBase64(data);
            String name = pathToFile.getFileName().toString();
            String hash = FileHash.calcularHashHex(data, "SHA-256");

            MessageImage message = MessageFactory.creatMessageImage(base64, name, hash);
            connection.send(message);
            System.out.println("Arquivo enviado com sucesso.");
        } 
        catch (IOException e) {
            System.out.println("Não foi possível enviar o arquivo: " + e.getMessage());
        }
        catch (NoSuchAlgorithmException e) {
            System.out.println("Não foi possível enviar o arquivo: " + e.getMessage());
        }
    }
}
