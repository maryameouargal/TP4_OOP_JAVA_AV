package tp.threads.gare;

public class Train extends Thread {
	private final Gare gare;
	private final int places;
	private final long tempsTrajet;
	private final long tempsArret;

	public Train(Gare gare, int places, long arriveeMs, long arretMs) {
		this.gare = gare;
		this.places = places;
		this.tempsTrajet = arriveeMs;
		this.tempsArret = arretMs;
	}

	@Override
	public void run() {
		try {
			// 1. Trajet jusqu'à la gare
			Thread.sleep(tempsTrajet);

			// 2. Arrivée
			gare.arriveeTrain(places);

			// 3. Temps d'arrêt en gare
			Thread.sleep(tempsArret);

			// 4. Départ
			gare.departTrain();

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}