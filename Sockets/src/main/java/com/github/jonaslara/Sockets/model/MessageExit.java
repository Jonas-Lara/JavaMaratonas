package com.github.jonaslara.Sockets.model;

import java.io.Serializable;

public class MessageExit implements Serializable, Message {
    private static final long serialVersionUID = 1L; 
    private String message;

    @Override
    public String toJson() {
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }

    @Override
    public void printInTerminal() {
       System.out.printf("Mensagem de Saída: %s%n%n", message);
    }

    public String getMessage() {
        return message;
    }

    public MessageExit(String message) {
        this.message = message;
    }

}
