package com.github.jonaslara.Sockets.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.github.jonaslara.Sockets.model.Message;
import com.github.jonaslara.Sockets.model.MessageExit;
import com.github.jonaslara.Sockets.model.MessageFile;
import com.github.jonaslara.Sockets.model.MessageImage;
import com.github.jonaslara.Sockets.model.MessageText;
import com.github.jonaslara.Sockets.server.handler.Handler;
import com.github.jonaslara.Sockets.server.handler.HandlerExit;
import com.github.jonaslara.Sockets.server.handler.HandlerFile;
import com.github.jonaslara.Sockets.server.handler.HandlerImage;
import com.github.jonaslara.Sockets.server.handler.HandlerText;

public class Server implements AutoCloseable {

    private final ServerSocket serverSocket;
    private final ExecutorService executor;
    private final Handler handler;
    private boolean running;

    public Server(final int port, Handler handler) throws IOException {
        this.serverSocket = new ServerSocket(port);
        this.executor = Executors.newVirtualThreadPerTaskExecutor();
        this.handler = handler;
        System.out.println("ServerSocket listening in: " + port);
    }

    public void start() throws IOException {

        running = true;

        while (running) {
            Socket client = serverSocket.accept();
            System.out.println("Client connected!");
            executor.submit(() -> request(client));
        }
    }

    private void request(Socket client) {
        try (
            Socket socket = client;
            ObjectInputStream input = new ObjectInputStream(socket.getInputStream())
        ) {

            String ip = socket.getInetAddress().getHostAddress();
            String host = socket.getInetAddress().getHostName();
            int clientPort = socket.getPort();
            System.out.printf("Client: %s:%d - %s%n", ip, clientPort, host);

            while (true) {
                Message message = desserializableRequest(input);
                
                if(message instanceof MessageFile messageFile) {
                    handler.receive(new HandlerFile(messageFile));
                } 
                else if(message instanceof MessageImage messageImage) {
                    handler.receive(new HandlerImage(messageImage));
                }
                else if(message instanceof MessageText messageText) {
                    handler.receive(new HandlerText(messageText));
                }
                else if(message instanceof MessageExit messageExit) {
                    handler.receive(new HandlerExit(messageExit));
                    handler.process();
                    break;
                }
                handler.process();
            }

        } catch (IOException e) {
            System.out.println("Cliente desconectado: " + e.getMessage());

        } catch (ClassNotFoundException e) {
            System.out.println("Mensagem inválida: " + e.getMessage());
        }
    }

    private Message desserializableRequest(ObjectInputStream input) throws IOException, ClassNotFoundException {
        return (Message) input.readObject();
    }

    @Override
    public void close() throws IOException {
        running = false;
        executor.close();
        serverSocket.close();
    }
}