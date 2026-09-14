package com.github.jonaslara.Sockets.client.command;

public class Invoker {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void reset(){
        this.command = null;
    }

    public void executeCommand(){
        if(command != null){
            this.command.execute();
        }
    }

}
