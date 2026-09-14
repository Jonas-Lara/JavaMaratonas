package com.github.jonaslara.Sockets.model;

import java.io.Serializable;

public class MessageImage implements Serializable, Message {
    private static final long serialVersionUID = 1L; 
    private String base64;
    private String hashFile;
    private String name;

    @Override
    public String toJson() {
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }

    @Override
    public void printInTerminal() {
        System.out.printf("Message: %s%nHash: %s%n%n", name, hashFile, base64);
    }

    public String getBase64() {
        return base64;
    }

    public String getHashFile() {
        return hashFile;
    }

    public String getName() {
        return name;
    }

    public MessageImage(String base64, String hashFile, String name) {
        this.base64 = base64;
        this.hashFile = hashFile;
        this.name = name;
    }

}
