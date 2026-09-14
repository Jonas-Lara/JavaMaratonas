package com.github.jonaslara.Sockets.model;

import java.io.Serializable;

public class MessageFile implements Serializable, Message {
    private static final long serialVersionUID = 1L; 
    private byte[] rawData;
    private String name;
    private String hashFile;

    @Override
    public String toJson() {
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }

    @Override
    public void printInTerminal() {
        System.out.printf("Message: %s%nHash: %s%n%n", name, hashFile);
    }

    public byte[] getRawData() {
        return rawData;
    }

    public String getName() {
        return name;
    }

    public String getHashFile() {
        return hashFile;
    }

    public MessageFile(byte[] rawData, String name, String hashFile) {
        this.rawData = rawData;
        this.name = name;
        this.hashFile = hashFile;
    }

}
