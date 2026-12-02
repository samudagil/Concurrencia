package org.example;

public class CamellosRunnable implements Runnable {

    private final Meta meta;
    private final String nombre;

    public CamellosRunnable(String name, Meta meta) {
        this.nombre = name;
        this.meta = meta;
    }

    @Override
    public void run() {
        try {

            System.out.println(nombre + " ha comenzado la carrera!! " + Thread.currentThread().getName());

            for (int vuelta = 1; vuelta <= 5; vuelta++) {
                int tiempo = 100 + (int) (Math.random() * 800);
                Thread.sleep(tiempo);
                System.out.println(nombre + " Completa la vuelta " + vuelta);
            }

            meta.llegarMeta(nombre);

        } catch (InterruptedException e) {
            System.err.println("Ha ocurrido un error: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

}
