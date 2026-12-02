package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TorneoSingle {

    public  static void comenzarTorneo() throws InterruptedException {
         /*
            Crea un unico hilo que:
            1. la tareas son secuenciales segun orden de envio
            2. Añl utilizar un proceso secuencial no necesitas herramientas de concurrencia
         */

        ExecutorService orchestrator = Executors.newSingleThreadExecutor();
        Meta meta = new Meta();
        ExecutorManager.executor(orchestrator,meta);
        orchestrator.shutdown();


    }

}
