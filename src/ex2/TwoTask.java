package ex2;

public class TwoTask implements Runnable {

	private final String pattern;
	private final int delay;

	public TwoTask(String pattern, int delay) {
		this.pattern = pattern;
		this.delay = delay;
	}

	@Override
	public void run() {
		for (int step = 1; step <= 5; step++) {
			System.out.println(Thread.currentThread().getName() + " -> " + pattern + " [" + step + "/5]");
			try {
				Thread.sleep(delay);
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
				return;
			}
		}
	}
}