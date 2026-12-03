import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CamelloBarrier implements Runnable {

	private final Meta meta;
	private final String nombre;
	private final CyclicBarrier barrier;
	public CamelloBarrier(String name, Meta meta, CyclicBarrier barrier) {
		this.nombre = name;
		this.meta = meta;
		this.barrier = barrier;
	}

	@Override
	public void run() {

		try {
			Thread.sleep(500 + (int) (Math.random() * 1237));
			System.out.println(nombre + " se esta preparando ");
			barrier.await();
			System.out.println(nombre + " ha comenzado la carrera " + Thread.currentThread().getName());
			for (int vuelta = 1; vuelta <= 5; vuelta++) {
				int tiempo = 100 + (int) (Math.random() * 1500);
				Thread.sleep(tiempo);

				System.out.println(nombre + " vuelta " + vuelta + " virtual: " + Thread.currentThread().isVirtual());

			}
			meta.llegarMeta(nombre);

		} catch (InterruptedException | BrokenBarrierException e) {
			// TODO: handle exception
			System.out.println("error: " + e.getMessage());
			Thread.currentThread().interrupt();

		}
	}
}