package ex1.b;

class Employee {

	private BankAccount bankAccount;
	private double salary;
	
	public Employee(String name, double salary) {
		this.salary = salary;
		this.bankAccount = new BankProxy(new BankAccountImpl("CGD", 0));
	}

	public BankAccount getBankAccount() {
		return bankAccount;
	}

	public void setBankAccount(BankAccount bankAccount) {
		this.bankAccount = bankAccount;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}

	public void deposit(double amount) {
		bankAccount.deposit(amount);
	}
}