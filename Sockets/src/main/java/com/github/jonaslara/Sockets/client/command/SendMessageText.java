package com.github.jonaslara.Sockets.client.command;

import java.io.IOException;
import java.util.Scanner;

import com.github.jonaslara.Sockets.client.ClientConnection;
import com.github.jonaslara.Sockets.model.MessageFactory;
import com.github.jonaslara.Sockets.model.MessageText;

public class SendMessageText implements Command {

  
    private final ClientConnection connection;
    private final Scanner scanner;

    public SendMessageText(ClientConnection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("=== Enviar mensagem de texto ===");
        System.out.print("Digite o caminho completo do arquivo: ");
        try{
            MessageText message = MessageFactory.createMessageText(scanner.nextLine());
            connection.send(message);
            System.out.println("Mensagem de saída enviada com sucesso.");
        }
        catch (IOException e) {
            System.out.println("Não foi possível enviar a mensagem " + e.getMessage());
        }
    }

}
