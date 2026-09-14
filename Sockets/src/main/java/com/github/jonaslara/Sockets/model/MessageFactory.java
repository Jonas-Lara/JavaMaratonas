package com.github.jonaslara.Sockets.model;

import java.io.Serializable;

public class MessageFactory implements Serializable{
    private static final long serialVersionUID = 1L; 

    public static MessageFile createMessageFile(byte[] rawData, String name, String hash){
        return new MessageFile(rawData, name, hash);
    };

    public static  MessageExit createMessageExit(String text){
        return new MessageExit(text);
    };

    public static  MessageImage creatMessageImage(String base64, String name, String hash){
        return new MessageImage(base64, hash, name);
    };

    public static MessageText createMessageText(String text){
        return new MessageText(text);
    }

} 
