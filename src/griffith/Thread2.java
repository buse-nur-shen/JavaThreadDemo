package griffith;

// Buse Nur Shen - 3135928

public class Thread2 extends Thread {

	private boolean running = true;

	public void run() {

		while (running) {
			System.out.println("I am still alive.");

			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				running = false;
			}

		}
		System.out.println("Thread stopped.");
	}

	public void stopRunning() {
		running = false;
	}

}