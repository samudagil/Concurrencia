package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
//            TorneosSync.comenzarTorneo();
           // TorneoCached.comenzarTorneo();
           // TorneoSingle.comenzarTorneo();
            
            TorneoSchedule.comenzarCarrera();

        } catch (InterruptedException e) {
            System.err.println("Error de sincronizacion " + e.getMessage() );

            Thread.currentThread().interrupt();
        }

    }
}