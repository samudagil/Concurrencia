package org.example;

public class Carrera {

    public static void correr(String nombre, Meta meta) {

        try {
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
