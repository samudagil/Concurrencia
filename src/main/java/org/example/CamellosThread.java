package org.example;

public class CamellosThread extends Thread {

    private final Meta meta;

    public CamellosThread(String name, Meta meta) {
        super(name);
        this.meta = meta;
    }

    @Override
    public void run() {;
        Carrera.correr(getName(), meta);
    }

}
