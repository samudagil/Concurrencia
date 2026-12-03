
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class TorneoWorkStealing {
	// opcion 1
	public static void comenzarTorneo() throws InterruptedException, ExecutionException {
		/*
		 * Esta variante hace que los Workers re-distribuyan las tareas pendientes en
		 * hilos disponibles en actividad (ForkJoinPool) for ossanche
		 */
		Meta meta = new Meta();
		ExecutorService orquestador = Executors.newWorkStealingPool(5);
		Future<String> camello1 = orquestador.submit(new CamelloCallable("Repsol", meta));
		Future<String> camello2 = orquestador.submit(new CamelloCallable("Cepsa", meta));
		Future<String> camello3 = orquestador.submit(new CamelloCallable("Ballenoil", meta));
		Future<String> camello4 = orquestador.submit(new CamelloCallable("Petroprix", meta));
		List<String> cronolog = List.of(camello1.get(), camello2.get(), camello3.get(), camello4.get());
		cronolog.forEach(System.out::println);
		orquestador.awaitTermination(7, TimeUnit.SECONDS);
	}

	// OPCION 2
	public static void comenzarTorneo(int n, String txt) throws InterruptedException, ExecutionException {
		/*
		 * Esta variante hace que los Workers re-distribuyan las tareas pendientes en
		 * hilos disponibles en actividad (ForkJoinPool) for ossanche
		 * 
		 * Consideraciones importantes:
		   - Es especialmente interesante para tareas intensivas en CPU y algoritmos que subdividen el trabajo.
           - El paralelismo indicado no equivale necesariamente a un límite estricto de hilos.
           - No garantiza el orden de ejecución de las tareas.
		 */
		Meta meta = new Meta();
		ExecutorService orquestador = Executors.newWorkStealingPool(n);
		CompletionService<String> fotoFinish = new ExecutorCompletionService<String>(orquestador);
		List<Callable<String>> caravana = List.of(
		new CamelloCallable("Repsol", meta),
		new CamelloCallable("Cepsa", meta),
		new CamelloCallable("Ballenoil", meta),
		new CamelloCallable("Petroprix", meta)
		);
		caravana.forEach(fotoFinish::submit); // mucho mejor
		for (int i = 1; i <= caravana.size(); i++) {
			Future<String> siguenteLLegada = fotoFinish.take();
			txt+="posicion: " + i + " " + siguenteLLegada.get()+"\n";
		}
		System.out.println(txt);
	
		orquestador.awaitTermination(7, TimeUnit.SECONDS);
	}
	// opcion 3

	public static void comenzarTorneo(int n) throws InterruptedException, ExecutionException {
		/*
		 * Esta variante hace que los Workers re-distribuyan las tareas pendientes en
		 * hilos disponibles en actividad (ForkJoinPool) for ossanche
		 */
		Meta meta = new Meta();
		ExecutorService orquestador = Executors.newWorkStealingPool(n);
		List<Callable<String>> caravana = List.of(new CamelloCallable("Repsol", meta),
				new CamelloCallable("Cepsa", meta), new CamelloCallable("Ballenoil", meta),
				new CamelloCallable("Petroprix", meta));
		List<Future<String>> cronolog = orquestador.invokeAll(caravana);
		cronolog.forEach(f -> {
			if (f.isDone())
				try {
					System.out.println(f.get());
				} catch (InterruptedException | ExecutionException e) {
					e.printStackTrace();
				}
		});
		orquestador.awaitTermination(7, TimeUnit.SECONDS);
	}
}
