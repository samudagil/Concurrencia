import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TorneoCached {
    public  static void comenzarTorneo() throws InterruptedException {
         /*
            Crea un pool de hilos que:
            1. Crea nuevos hilos bajo demanda
            2. Reutiliza los nuevos hilos cuando estan disponibles
            3. Elimina los hilos disponibles tras 60 segundos de inactividad
            4. No establece un limite fijo de hilos
         */

        ExecutorService orchestrator = Executors.newCachedThreadPool();
        Meta meta = new Meta();
        ExecutorManager.executor(orchestrator,meta);
        orchestrator.shutdown();


    }
}

