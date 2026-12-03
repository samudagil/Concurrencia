
public class CamelloThread extends Thread {
	private final Meta meta;

	public CamelloThread(String name, Meta meta) {
		super(name);
		this.meta = meta;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		Carrera.correr(getName(), meta);

	}
}
