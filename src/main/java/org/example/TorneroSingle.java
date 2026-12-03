import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TorneroSingle {
	public static void comenzarTorneo() throws InterruptedException {
		ExecutorService orquestador = Executors.newCachedThreadPool();
		Meta meta = new Meta();
		ExecutorManager.executor(orquestador, meta);
		orquestador.execute(new CamelloRunnable("Camello + j", meta));

	}
}
