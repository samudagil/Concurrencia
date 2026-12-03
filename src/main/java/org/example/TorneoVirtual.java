
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TorneoVirtual {
	public static void startTorneo() throws InterruptedException, ExecutionException{
		Meta meta = new Meta();
		/*
		 * En lugar de utilizar hilos de la plataforma, creea un hilo virtual por tarea
		 */
		ExecutorService orquestador = Executors.newVirtualThreadPerTaskExecutor();
		ExecutorService exec = Executors.newCachedThreadPool();
		
		List<Callable<String>> caravanaVirtual = new ArrayList<>();
		List<Callable<String>> caravanaReal = new ArrayList<>();
		for (int i = 0; i <= 50; i++) {
			if (i%2==0) caravanaVirtual.add(new CamelloCallable(NombresCamellos.NOMBRES.get(i), meta));	
			else  caravanaReal.add(new CamelloCallable(NombresCamellos.NOMBRES.get(i), meta));
		}
		exec.invokeAll(caravanaReal);
		orquestador.invokeAll(caravanaVirtual);
		if(orquestador.isTerminated() && exec.isTerminated() ) {
			orquestador.shutdown();
			exec.shutdown();
		}
//		Thread.sleep(15000);
//		List<Runnable> pendientes = orquestador.shutdownNow();
//		pendientes.forEach(r -> orquestador.execute(r));
	}
}
