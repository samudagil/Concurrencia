import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Callable;

public class CamelloCallable implements Callable<String>{
	private final Meta meta;
	private final String nombre;

	public CamelloCallable(String name, Meta meta) {
		this.nombre = name;
		this.meta = meta;
	}

	@Override
	public String call() {
		// TODO Auto-generated method stub
		Instant begin = Instant.now();
		try {
			System.out.println(nombre + " ha comenzado la carrera " + Thread.currentThread().getName());
			for (int vuelta = 1; vuelta <= 5; vuelta++) {
				int tiempo = 100 + (int) (Math.random() * 1500);
				Thread.sleep(tiempo);

				System.out.println(nombre + " vuelta " + vuelta+ " virtual: " + Thread.currentThread().isVirtual());
			}
			meta.llegarMeta(nombre);

		} catch (InterruptedException e) {
			// TODO: handle exception >:D
			System.out.println("error: " + e.getMessage());
			Thread.currentThread().interrupt();

		}
		Instant end = Instant.now();
		Duration duration = Duration.between(begin, end);
		return nombre + " ha tardado " + ((double)duration.toMillis())/1000 + " segundos.";
	}
}
