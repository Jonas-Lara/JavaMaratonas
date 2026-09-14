package com.github.jonaslara.Sockets.server.handler;

import com.github.jonaslara.Sockets.model.MessageExit;

public class HandlerExit implements HandlerStrategy {
    private MessageExit message;

    public HandlerExit(MessageExit message){
        this.message = message;
    }

    @Override
    public Boolean handler() {
        message.printInTerminal();
        return true;
    }
}
