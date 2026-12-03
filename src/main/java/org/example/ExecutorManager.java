
import java.util.concurrent.ExecutorService;

public class ExecutorManager {

    public static void executor(ExecutorService orchestrator, Meta meta){
        orchestrator.execute(new CamelloRunnable("Luna", meta));
        orchestrator.execute(new CamelloRunnable("Sol", meta));
        orchestrator.execute(new CamelloRunnable("Atocha", meta));
        orchestrator.execute(new CamelloRunnable("Chamartin", meta));
        orchestrator.execute(new CamelloRunnable("Turbo", meta));
        orchestrator.execute(new CamelloRunnable("Pedro", meta));
    }

}

