
public class Carrera {
	public static void correr(String nombre, Meta meta) {

		try {
			for (int vuelta = 1; vuelta <= 5; vuelta++) {
				int tiempo = 100 + (int) (Math.random() * 1500);
				Thread.sleep(tiempo);

				System.out.println(nombre + " vuelta " + vuelta);
			}
			meta.llegarMeta(nombre);
			
		} catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println("error: " + e.getMessage());
			Thread.currentThread().interrupt();

		}
	}
}
