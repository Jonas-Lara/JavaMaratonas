package com.github.jonaslara.Sockets.client.command;

import java.io.IOException;

import com.github.jonaslara.Sockets.client.ClientConnection;
import com.github.jonaslara.Sockets.model.MessageExit;
import com.github.jonaslara.Sockets.model.MessageFactory;

public class SendMessageExit implements Command {


    private final ClientConnection connection;

    public SendMessageExit(ClientConnection connection) {
        this.connection = connection;
    }

    @Override
    public void execute() {
        try{
            MessageExit message = MessageFactory.createMessageExit("CLIENTE SAIU");
            connection.send(message);
            System.out.println("Mensagem de saída enviada com sucesso.");
        }
        catch (IOException e) {
            System.out.println("Não foi possível enviar a mensagem de saída " + e.getMessage());
        }
    }

}
