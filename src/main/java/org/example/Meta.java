package org.example;

public class Meta {

    private int posicion = 0;

    public synchronized void llegarMeta(String nombre) {
        synchronized (this) {
            int currentPosicion = posicion;
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        posicion = currentPosicion + 1;

        System.out.println(nombre + " ha lleago en la posicicon " + posicion);

            if (posicion == 1) {
                System.err.println("Ha ganado " + nombre);
            }
        }
    }

}
