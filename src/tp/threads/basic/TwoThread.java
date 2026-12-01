package tp.threads.basic;

public class TwoThread extends Thread {

	static void pause(long ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("[" + i + "] " + getName() + " is now executing");
			pause(200);
		}
		System.out.println("// " + getName() + " finished ");
	}

	public static void main(String[] args) {
		// Nombre de threads (défaut = 3)
		int n = 3;
		if (args.length > 0) {
			try {
				n = Integer.parseInt(args[0]);
			} catch (NumberFormatException e) {
				System.out.println("Invalid argument, using n = 3");
			}
		}
		if (n < 1)
			n = 1;
		if (n > 10)
			n = 10;

		// Créer et démarrer
		TwoThread[] tab = new TwoThread[n];
		for (int i = 0; i < n; i++) {
			tab[i] = new TwoThread();
			tab[i].setName("Worker-" + (i + 1));
			tab[i].start();
		}

		// Attendre la fin de chaque thread
		for (int i = 0; i < n; i++) {
			try {
				tab[i].join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		System.out.println("All threads finished ");
	}
}