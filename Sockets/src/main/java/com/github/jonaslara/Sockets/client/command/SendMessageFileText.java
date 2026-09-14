package com.github.jonaslara.Sockets.client.command;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

import com.github.jonaslara.Sockets.client.ClientConnection;
import com.github.jonaslara.Sockets.model.MessageFactory;
import com.github.jonaslara.Sockets.model.MessageFile;
import com.github.jonaslara.Sockets.util.FileHash;

public class SendMessageFileText implements Command {

    private final ClientConnection connection;
    private final Scanner scanner;

    public SendMessageFileText(ClientConnection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("=== Enviar arquivo de texto ===");
        System.out.print("Digite o caminho completo do arquivo: ");

        try {
            Path pathToFile = Paths.get(scanner.nextLine());
            byte[] data = Files.readAllBytes(pathToFile);
            String name = pathToFile.getFileName().toString();
            String hash = FileHash.calcularHashHex(data, "SHA-256");

            MessageFile message = MessageFactory.createMessageFile(data, name, hash);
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