package org.example;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TorneoSchedule {

    public static void comenzarCarrera () throws InterruptedException{
        /*

        Permite programar tareas para que se ejecuten despues de un determinado tiempo
        o de forma periódica.
        1. schedule () = ejecuta una tarea despues de un retraso

         */
        Meta meta = new Meta();
        ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(5);

        System.out.println("Preparados para comenzar la carrera");

        orchestrator.schedule(new CamellosRunnable("Viento", meta), 0, TimeUnit.SECONDS);
        orchestrator.schedule(new CamellosRunnable("Luna", meta), 2, TimeUnit.SECONDS);
        orchestrator.schedule(new CamellosRunnable("Aureo", meta), 4, TimeUnit.SECONDS);
        orchestrator.schedule(new CamellosRunnable("aGas", meta), 6, TimeUnit.SECONDS);
        orchestrator.schedule(new CamellosRunnable("TDI", meta), 8, TimeUnit.SECONDS);

        orchestrator.shutdown();
    }

}
