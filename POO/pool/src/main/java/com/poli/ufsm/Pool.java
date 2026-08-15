package com.poli.ufsm;

public interface Pool<K> {

    K acquire();
    void release(K t);

}
