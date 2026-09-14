package com.github.jonaslara.Sockets;

import java.io.IOException;

import com.github.jonaslara.Sockets.client.ClientConnection;
import com.github.jonaslara.Sockets.client.ClientRunnable;
import com.github.jonaslara.Sockets.client.command.Invoker;


public class AppClient {
    private static String SERVER_IP = "127.0.0.1";
    private static int SERVER_PORT = 6700;
    public static void main(String[] args) {
        System.out.println("Hello Client!");

        try{

            ClientConnection client = new ClientConnection(SERVER_IP, SERVER_PORT);
            Invoker invoker = new Invoker();
            ClientRunnable clientRunnable = new ClientRunnable(client, invoker);
            Thread clienThread = new Thread(clientRunnable);
            clienThread.start();

        } catch (IOException e){
            System.out.println("Erro ao enviar mensagem: " + e.getMessage());
        }
       
    }
}
