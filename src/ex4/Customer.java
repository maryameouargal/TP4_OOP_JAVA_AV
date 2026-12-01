package ex4;

class Customer {
	private int balance = 10000;

	synchronized void withdraw(int amount) {
		System.out.println(Thread.currentThread().getName() + " wants to withdraw " + amount);

		while (balance < amount) {
			System.out.println("Not enough funds. Waiting for a deposit...");
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}
		balance -= amount;
		System.out.println("Withdrawal of " + amount + " completed. Remaining: " + balance);
	}

	synchronized void deposit(int amount) {
		System.out.println(Thread.currentThread().getName() + " makes a deposit of " + amount);
		balance += amount;
		System.out.println("Deposit completed. New balance: " + balance);
		notifyAll();
	}
}