package com.github.jonaslara.Sockets;

import java.io.IOException;
import com.github.jonaslara.Sockets.server.Server;
import com.github.jonaslara.Sockets.server.handler.Handler;

public class AppServer {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Uso: AppServer <porta>");
            return;
        }

        int port = Integer.parseInt(args[0]);
        Handler handler = new Handler();

        try (Server server = new Server(port, handler)) {
            System.out.println("Hello Server");
            server.start();
        } catch (IOException e) {
            System.out.println("Falha ao iniciar servidor: " + e.getMessage());
        }

    }
}
