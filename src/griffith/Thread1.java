package griffith;

import java.util.Random;

//Buse Nur Shen - 3135928

public class Thread1 extends Thread {

	public void run() {

		int head = 0;
		int tail = 0;

		Random random = new Random();

		for (int i = 0; i < 1000; i++) {
			int toss = random.nextInt(2);
			if (toss == 0) {
				head++;
			} else {
				tail++;
			}
		}

		System.out.println("Head: " + head);
		System.out.println("Tail: " + tail);

	}

}