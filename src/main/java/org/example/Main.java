import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutionException;

public class Main {
	public static void main(String[] args) throws ExecutionException {
		try {
			String titleReport = "-".repeat(50)+"\nReporte Final\n"+"-".repeat(50)+"\n";
			//TorneoSyncroniz.comenzarTorneo();
			//TorneoCached.comenzarTorneo();
			//TorneoSchedule.comenzarCarrera(0, 1000, 5);
			//TorneoWorkStealing.comenzarTorneo(4, titleReport);
			//TorneoVirtual.startTorneo();
			CyclicBarrier barrier = new CyclicBarrier(5, () -> System.out.println("TODOS PREPA!!!"));
			TorneoFixed.comenzarTorneo(5, barrier);
		} catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println("Error de sync " + e.getMessage());
			Thread.currentThread().interrupt();
		}
	}
}
