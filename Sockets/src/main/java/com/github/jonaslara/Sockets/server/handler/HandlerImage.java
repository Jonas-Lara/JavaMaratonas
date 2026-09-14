package com.github.jonaslara.Sockets.server.handler;

import java.nio.file.Path;
import java.nio.file.Paths;

import com.github.jonaslara.Sockets.model.MessageImage;

public class HandlerImage implements HandlerStrategy {
    private MessageImage message;
    private Boolean saveFile;

    public HandlerImage(MessageImage message){
        this.message = message;
        this.saveFile = true;
    }

    @Override
    public Boolean handler() {
        if(this.saveFile){
            Path file = Paths.get("base64.tx");
            System.out.println("salvou o arquivo");
        }
       
        message.printInTerminal();
        return true;
    }

}
