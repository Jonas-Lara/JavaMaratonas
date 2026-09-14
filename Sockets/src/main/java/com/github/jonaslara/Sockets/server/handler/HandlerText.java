package com.github.jonaslara.Sockets.server.handler;

import com.github.jonaslara.Sockets.model.MessageText;

public class HandlerText implements HandlerStrategy {
    private MessageText message;

    public HandlerText(MessageText message){
        this.message = message;
    }

    @Override
    public Boolean handler() {
        message.printInTerminal();
        return true;
    }
}
