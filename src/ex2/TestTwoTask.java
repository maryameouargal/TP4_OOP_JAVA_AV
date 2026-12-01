package ex2;

public class TestTwoTask {

	public static void main(String[] args) {
		new Thread(new TwoTask("**", 500), "T1").start();
		new Thread(new TwoTask("--", 500), "T2").start();
	}
}
