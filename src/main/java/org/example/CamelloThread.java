package org.example;

public class CamelloThread extends Thread {
    private final Meta meta;

    public CamelloThread(String name, Meta meta) {
        super(name);
        this.meta = meta;
    }

    @Override
    public void run() {
        Carrera.correr(getName(), meta);

    }
}
