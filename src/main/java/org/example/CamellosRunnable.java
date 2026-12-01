package org.example;

public class CamellosRunnable implements Runnable {

    private final Meta meta;
    private final String nombre;

    public CamellosRunnable(String name, Meta meta) {
        this.nombre = name;
        this.meta = meta;
    }

    @Override
    public void run() {;
        Carrera.correr(nombre, meta);
    }

}
