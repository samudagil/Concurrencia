
public class TorneoSyncroniz {
	public static void comenzarTorneo() throws InterruptedException {
		Meta meta = new Meta();
		CamelloThread c1 = new CamelloThread("Chepas", meta);
		CamelloThread c2 = new CamelloThread("Seco", meta);
		Thread c3 = new Thread(new CamelloRunnable("Pelusa", meta));
		Thread c4 = new Thread(new CamelloRunnable("Viento", meta));

		System.out.println("comienza carrera !!!");

		c1.start();
		c2.start();
		c3.start();
		c4.start();

		c1.join();
		c2.join();
		c3.join();
		c4.join();

		System.out.println("Carrera finalizada !!!");

	}
}
