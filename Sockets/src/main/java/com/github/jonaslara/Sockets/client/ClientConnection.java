package com.github.jonaslara.Sockets.client;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.github.jonaslara.Sockets.model.Message;

public class ClientConnection implements AutoCloseable {

    private final Socket socket;
    private final ObjectOutputStream output;

    public ClientConnection(String host, int port) throws IOException {
        this.socket = new Socket(host, port);
        this.output = new ObjectOutputStream(socket.getOutputStream());
        this.output.flush();
        this.output.reset();
    }

    public void send(Message message) throws IOException {
        output.writeObject(message);
        output.flush();
    }

    @Override
    public void close() throws IOException {
        socket.close();
    }
}