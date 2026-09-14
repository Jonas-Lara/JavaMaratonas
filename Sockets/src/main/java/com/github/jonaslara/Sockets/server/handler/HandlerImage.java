package com.github.jonaslara.Sockets.server.handler;

import com.github.jonaslara.Sockets.model.MessageImage;

public class HandlerImage implements HandlerStrategy {
    private MessageImage message;
    private Boolean saveFile;

    public HandlerImage(MessageImage message){
        this.message = message;
    }

    @Override
    public Boolean handler() {
        if(this.saveFile){
            System.out.println("salvou o arquivo");
        }
        message.printInTerminal();
        return true;
    }

}
