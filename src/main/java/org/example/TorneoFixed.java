package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TorneoFixed {

    public  static void comenzarTorneo(int n) throws InterruptedException {
        /*
            Crea un pool de hilos que:
            1. Tiene n hilos que pasas por argumento
            2. Cuando todos los hilos estan ocupados, las tareas estan en cola,
             hasta que hay un hilo disponible.
         */
        ExecutorService orchestrator = Executors.newFixedThreadPool(n);

        Meta meta = new Meta();


        ExecutorManager.executor(orchestrator,meta);

        orchestrator.shutdown();


    }

}
