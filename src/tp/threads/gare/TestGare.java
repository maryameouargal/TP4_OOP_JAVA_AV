package tp.threads.gare;

public class TestGare {
	public static void main(String[] args) {
		Gare gare = new Gare();

		// Lancement des 5 passagers
		for (int i = 1; i <= 5; i++) {
			new Thread(new Passager("Passager-" + i, gare)).start();
		}

		// Lancement d'un train de 3 places (arrive après 3s, reste 2s)
		new Thread(new Train(gare, 3, 3000, 2000), "Train-1").start();
	}
}