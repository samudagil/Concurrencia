
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class TorneoSchedule {

	public static void comenzarCarrera() throws InterruptedException {
		/*
		 * 
		 * Permite programar tareas para que se ejecuten despues de un determinado
		 * tiempo o de forma periódica. 1. schedule () = ejecuta una tarea despues de un
		 * retraso
		 * 
		 */
		Meta meta = new Meta();
		ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(6);

		System.out.println("Preparados para comenzar la carrera");

		orchestrator.schedule(new CamelloRunnable("Viento", meta), 0, TimeUnit.SECONDS);
		orchestrator.schedule(new CamelloRunnable("Luna", meta), 2, TimeUnit.SECONDS);
		orchestrator.schedule(new CamelloRunnable("Tabacco", meta), 4, TimeUnit.SECONDS);
		orchestrator.schedule(new CamelloRunnable("aGas", meta), 6, TimeUnit.SECONDS);
		orchestrator.schedule(new CamelloRunnable("TDI", meta), 8, TimeUnit.SECONDS);

		orchestrator.shutdown();
	}

	public static void comenzarCarrera(int delay, int interv) throws InterruptedException, ExecutionException {
		/*
		 * 
		 * Permite programar tareas para que se ejecuten despues de un determinado
		 * tiempo o de forma periódica. 2. scheduleAtFixedRate() = ejecuta una tarea despues de un
		 * retraso y la repite con un intervalo de tiempo.
		 * 
		 */
		
		Meta meta = new Meta();
		ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(6);

		System.out.println("Preparados para comenzar la carrera !");
		ScheduledFuture<?> emisionDiferida = orchestrator.scheduleAtFixedRate(
				() -> System.err.println("Manolo lama: La carrera continua!!!!!!"),
				delay,
				interv, 
				TimeUnit.MILLISECONDS);
		
		Future<?> camel1 = orchestrator.submit(new CamelloRunnable("Viento", meta));
		Future<?> camel2 = orchestrator.submit(new CamelloRunnable("Gorgojo", meta));
		Future<?> camel3 = orchestrator.submit(new CamelloRunnable("Luna", meta));
		Future<?> camel4 = orchestrator.submit(new CamelloRunnable("Canas", meta));
		Future<?> camel5 = orchestrator.submit(new CamelloRunnable("Cassete", meta));
		camel1.get();
		camel2.get();
		camel3.get();
		camel4.get();
		camel5.get();

		emisionDiferida.cancel(false);
		orchestrator.shutdown();
	}
	public static void comenzarCarrera(int delay, int interv, int threads) throws InterruptedException, ExecutionException {
		/*
		 * 
		 * Permite programar tareas para que se ejecuten despues de un determinado
		 * tiempo o de forma periódica. 2. scheduleAtFixedRate() = ejecuta una tarea despues de un
		 * retraso y la repite con un intervalo de tiempo.
		 * 
		 */
		
		Meta meta = new Meta();
		ScheduledExecutorService orchestrator = Executors.newScheduledThreadPool(threads);

		System.out.println("Preparados para comenzar la carrera !");
		ScheduledFuture<?> emisionDiferida = orchestrator.scheduleWithFixedDelay(
				() -> System.err.println("Manolo lama: La carrera continua!!!!!!"),
				delay,
				interv, 
				TimeUnit.MILLISECONDS);
		
		Future<?> camel1 = orchestrator.submit(new CamelloRunnable("Viento", meta));
		Future<?> camel2 = orchestrator.submit(new CamelloRunnable("Gorgojo", meta));
		Future<?> camel3 = orchestrator.submit(new CamelloRunnable("Luna", meta));
		Future<?> camel4 = orchestrator.submit(new CamelloRunnable("Canas", meta));
		Future<?> camel5 = orchestrator.submit(new CamelloRunnable("Cassete", meta));
		camel1.get();
		camel2.get();
		camel3.get();
		camel4.get();
		camel5.get();

		emisionDiferida.cancel(false);
		orchestrator.shutdown();
	}
}
