package griffith;

import java.util.Scanner;

//Buse Nur Shen - 3135928

public class Lab1 {

	public static void main(String[] args) {

		// Question1
		Thread1 t1 = new Thread1();
		t1.start();

		// Question 2
		Thread2 t2 = new Thread2();
		t2.start();

		Scanner input = new Scanner(System.in);
		input.nextLine();

		t2.stopRunning();

	}
}
