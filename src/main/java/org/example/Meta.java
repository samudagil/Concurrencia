package org.example;

public class Meta {

    private int posicion = 0;

    public int llegarMeta(String nombre) {
        //synchronized (this) {
            int currentPosicion = posicion;
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        }
        posicion = currentPosicion + 1;

        System.out.println(nombre + " ha llegado en la posicion " + posicion);

            if (posicion == 1) {
                System.err.println("Ha ganado " + nombre);
            }
       // }
        return posicion;
    }

}
