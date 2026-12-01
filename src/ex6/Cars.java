package ex6;

import java.util.concurrent.ThreadLocalRandom;

public class Cars implements Runnable {
	private final CarPark carpark;
	private final String nom;

	public Cars(String nom, CarPark carpark) {
		this.nom = nom;
		this.carpark = carpark;
	}

	@Override
	public void run() {
		Thread.currentThread().setName(nom);

		carpark.arrive();
		try {
			// La voiture reste entre 0 et 10 secondes
			int tempsParking = ThreadLocalRandom.current().nextInt(10) * 1000;
			Thread.sleep(tempsParking);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}
		carpark.depart();
	}
}
