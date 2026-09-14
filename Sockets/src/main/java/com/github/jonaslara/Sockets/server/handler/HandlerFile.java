package com.github.jonaslara.Sockets.server.handler;

import com.github.jonaslara.Sockets.model.MessageFile;

/**
 * @author Jonas
 * HandlerFile tratar mensagens com base64 de pequenas fotos e bytes de arquivo
 */
public class HandlerFile implements HandlerStrategy {
    private MessageFile message;
    private Boolean saveFile;

    public HandlerFile(MessageFile message){
        this.message = message;
        this.saveFile = false;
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
