package ex2;

public class TestAlphabetRunnable {

	public static void main(String[] args) {
		Thread alpha1 = new Thread(new AlphabetRunnable(5), "\n Alpha");
		Thread beta = new Thread(new AlphabetRunnable(5), "\n Beta");
		Thread omega = new Thread(new AlphabetRunnable(5), "\n Omega");

		alpha1.start();
		beta.start();
		omega.start();
	}
}
