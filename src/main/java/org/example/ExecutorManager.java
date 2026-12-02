package org.example;

import java.util.concurrent.ExecutorService;

public class ExecutorManager {

    public static void executor(ExecutorService orchestrator, Meta meta){
        orchestrator.execute(new CamellosRunnable("Luna", meta));
        orchestrator.execute(new CamellosRunnable("Sol", meta));
        orchestrator.execute(new CamellosRunnable("Atreyu", meta));
        orchestrator.execute(new CamellosRunnable("FollowMe", meta));
        orchestrator.execute(new CamellosRunnable("Turbo", meta));
        orchestrator.execute(new CamellosRunnable("TDI", meta));
        orchestrator.execute(new CamellosRunnable("aGases", meta));
        orchestrator.execute(new CamellosRunnable("Estirao", meta));
        orchestrator.execute(new CamellosRunnable("Potentis", meta));
        orchestrator.execute(new CamellosRunnable("Artax", meta));
        orchestrator.execute(new CamellosRunnable("Furia", meta));
        orchestrator.execute(new CamellosRunnable("Jarrines", meta));
        orchestrator.execute(new CamellosRunnable("teLLevo", meta));
        orchestrator.execute(new CamellosRunnable("deFogueo", meta));
        orchestrator.execute(new CamellosRunnable("Fusilen", meta));
    }

}
