package com.github.jonaslara.Sockets.client;

import java.io.IOException;
import java.util.Scanner;

import com.github.jonaslara.Sockets.client.command.Invoker;
import com.github.jonaslara.Sockets.client.command.SendImageBase64;
import com.github.jonaslara.Sockets.client.command.SendMessageExit;
import com.github.jonaslara.Sockets.client.command.SendMessageFileText;
import com.github.jonaslara.Sockets.client.command.SendMessageText;

/**
 * @author Jonas
 * ClientRunnable
 * @implNote Inversão de dependência com a classe connection
 */
public class ClientRunnable implements Runnable {

    private final Invoker invoker;
    private final ClientConnection connection;

    public ClientRunnable(ClientConnection connection, Invoker invoker) {
        this.connection = connection;
        this.invoker = invoker;
    }
  

    @Override 
    public void run() {
       try (
        Scanner scanner = new Scanner(System.in); 
        connection;
        ) {
            System.out.println("Client Connected");
            Boolean running = true;

            while (running) {
                showMenu();
                String option = scanner.nextLine();
                switch (option) {
                    case "1":
                        invoker.setCommand(new SendMessageText(connection, scanner));
                        break;
                    case "2":
                        invoker.setCommand(new SendMessageFileText(connection, scanner));
                        break;
                    case "3":
                        invoker.setCommand(new SendImageBase64(connection, scanner));
                        break;
                    case "4":
                        invoker.setCommand(new SendMessageExit(connection));
                        running = false;
                        break;

                    default:
                        System.out.println("opção inválida");
                        invoker.reset();
                        break;
                }
                invoker.executeCommand();
            }
          
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showMenu() {

        System.out.println();
        System.out.println("===== MENU =====");
        System.out.println("(1) Enviar mensagem de texto");
        System.out.println("(2) Enviar arquivo de texto");
        System.out.println("(3) Enviar base64 de imagem");
        System.out.println("(4) Sair");
        System.out.print("Escolha uma opção: ");
    }

}
