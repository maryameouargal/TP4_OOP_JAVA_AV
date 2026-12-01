package tp.threads.compte;

public class Operation extends Thread {

	private final Compte compte;

	public Operation(String nom, Compte c) {
		super(nom);
		this.compte = c;
	}

	@Override
	public void run() {
		while (true) {
			int montant = (int) (Math.random() * 10_000);
			compte.ajouter(montant);
			compte.retirer(montant);
			int courant = compte.getSolde();
			if (courant != 0) {
				System.out.println("\n>>> " + getName() + " detects solde=" + courant);
				System.exit(1);
			}
		}
	}

	public static void main(String[] args) {
		Compte c = new Compte();
		int nbThreads = 20;
		for (int i = 0; i < nbThreads; i++) {
			String nom = "T" + (i + 1);
			new Operation(nom, c).start();
		}
	}
}