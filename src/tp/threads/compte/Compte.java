package tp.threads.compte;

public class Compte {
	private int solde = 0;

	public synchronized void ajouter(int s) {
		solde += s;
		System.out.print(" +" + s);
	}

	public synchronized void retirer(int s) {
		solde -= s;
		System.out.print(" -" + s);
	}

	// atomic pair: correct version of Part 4
	public synchronized void operationNulle(int s) {
		ajouter(s);
		retirer(s);
	}

	public synchronized int getSolde() {
		return solde;
	}
}