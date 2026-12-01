package ex6;

import java.util.concurrent.ThreadLocalRandom;

public class CarPark {
	private int capacity;

	public CarPark(int capacity) {
		this.capacity = capacity;
	}

	public synchronized void arrive() {
		String nom = Thread.currentThread().getName();
		System.out.println(nom + " arrive à l'entrée.");

		// Attente si le parking est plein
		while (capacity == 0) {
			System.out.println(nom + " attend dehors...");
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		// Entrée dans le parking
		capacity--;
		System.out.println(">> " + nom + " se gare. [Places libres : " + capacity + "]");
	}

	public synchronized void depart() {
		String nom = Thread.currentThread().getName();

		capacity++;
		System.out.println("<< " + nom + " quitte le parking. [Places libres : " + capacity + "]");

		// Réveille les voitures en attente
		notifyAll();
	}

	public static void main(String[] args) {
		CarPark carpark = new CarPark(4);

		for (int i = 0; i < 20; i++) {
			try {
				// Espacement entre 0 et 2 secondes
				int delai = ThreadLocalRandom.current().nextInt(2) * 1000;
				Thread.sleep(delai);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			new Thread(new Cars("Voiture-" + i, carpark)).start();
		}
	}
}