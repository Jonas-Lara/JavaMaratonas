package com.github.jonaslara.Sockets.server.handler;

/**
 * @author Jonas
 * Handler guardar a estratégia para processar determinada mensagem recibida pelo servidor na rede
 */
public class Handler {
    private HandlerStrategy handlerStrategy;

    public void receive(HandlerStrategy strategy){
        this.handlerStrategy = strategy;
    }

    public Boolean process(){
        return handlerStrategy.handler();
    }

    public Handler(){}
}
