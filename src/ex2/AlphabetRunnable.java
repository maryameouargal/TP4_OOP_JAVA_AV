package ex2;

public class AlphabetRunnable implements Runnable {

	private final int pause;

	public AlphabetRunnable(int pause) {
		this.pause = pause;
	}

	@Override
	public void run() {
		for (char c = 'A'; c <= 'Z'; c++) {
			System.out.print(Thread.currentThread().getName() + ":" + c + " ");
			try {
				Thread.sleep(pause);
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
				return;
			}
		}
		System.out.println();
	}
}