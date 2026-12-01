package tp.threads.gare;

public class Gare {
	private boolean trainPresent = false;
	private int placesDispo = 0;

	// Appelé par les passagers
	public synchronized void attendreTrain(String nomPassager) throws InterruptedException {
		System.out.println(nomPassager + " : patiente sur le quai");

		// Boucle while obligatoire pour éviter les faux réveils
		while (!trainPresent || placesDispo == 0) {
			wait();
		}

		// Embarquement
		placesDispo--;
		System.out.println(nomPassager + " : monte dans le train (Reste " + placesDispo + " places)");
	}

	// Appelé par le train
	public synchronized void arriveeTrain(int places) {
		this.trainPresent = true;
		this.placesDispo = places;
		System.out.println("\n LE TRAIN ARRIVE (" + places + " places dispo) ");
		notifyAll(); // Réveille tous les passagers en attente
	}

	// Appelé par le train
	public synchronized void departTrain() {
		this.trainPresent = false;
		System.out.println("LE TRAIN REPART\n");
	}
}