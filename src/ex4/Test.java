package ex4;

class Test {
	public static void main(String[] args) {
		Customer c = new Customer();

		Thread t1 = new Thread(() -> c.withdraw(15000), "Withdrawer");
		Thread t2 = new Thread(() -> c.deposit(10000), "Depositor");

		t1.start();
		t2.start();
	}
}
