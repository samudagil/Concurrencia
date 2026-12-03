
public class CamelloRunnable implements Runnable {

	private final Meta meta;
	private final String nombre;

	public CamelloRunnable(String name, Meta meta) {
		this.nombre = name;
		this.meta = meta;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			System.out.println(nombre + " ha comenzado la carrera " + Thread.currentThread().getName());
			for (int vuelta = 1; vuelta <= 5; vuelta++) {
				int tiempo = 100 + (int) (Math.random() * 1500);
				Thread.sleep(tiempo);

				System.out.println(nombre + " vuelta " + vuelta + " virtual: " + Thread.currentThread().isVirtual());
				
			}
			meta.llegarMeta(nombre);

		} catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println("error: " + e.getMessage());
			Thread.currentThread().interrupt();

		}
	}
}
