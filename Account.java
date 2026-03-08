package ro.uvt.fi.dp;

/* ISSUE 2
The account manages balance, interest calculation, transfer logic and string
representation. This violates the Single Responsibility Principle
* */

public abstract class Account implements Operations {

	/*ISSUE 8
	Properties like account code or amount should be private. This violates OOP's
	encapsulation principle
	NOW SOLVED
	The fields are now private
	* */
	private String accountCode = null; //IBAN
	private double amount = 0;

	protected Account(String accountCode, double amount) {
		this.accountCode = accountCode;
		depose(amount);
	}

	public double getAmount() {
		return amount;
	}

	@Override
	public double getTotalAmount() {

		return amount + amount * getInterest();
	}

	@Override
	public void depose(double amount) {

		if (amount <= 0) {
			throw new IllegalArgumentException("Deposit amount must be positive");
		}
		this.amount += amount;

		AppLogger.getInstance().log(
				"Deposit of " + amount + " in account " + accountCode
		);
	}

	/*
	ISSUE 5
	Both of these methods (depose and retrieve) don't validate any input values,
	leading to a possibility of invalid state
	NOW SOLVED
	Added input validation for deposit and withdraw operations
   	to prevent invalid values and invalid account states.
	* */

	@Override
	public void retrieve(double amount) {

		if (amount <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be positive");
		}

		if (amount > this.amount) {
			throw new IllegalArgumentException("Insufficient funds");
		}

		this.amount -= amount;
		AppLogger.getInstance().log(
				"Withdrawal of " + amount + " from account " + accountCode
		);
	}

	@Override
	public abstract String toString();

	public String getAccountCode() {
		return accountCode;
	}

	/* ISSUE 1
	The problem with getInterest() method is that it uses if statements
	* depending on the enum type. If a new currency is added, the method
	* must be modified, thing that breaks the OCP because the class is not closed
	* for modification
	NOW SOLVED!
	Replaced conditional logic based on enum TYPE with polymorphism.
   	The Account class is now abstract and each account type (RonAccount, EurAccount)
   	implements its own getInterest() method. This respects OCP because now you can add
   	new currencies without modifying any of the existing code
	*/


	public abstract double getInterest();

	/* ISSUE 6
	* The transfer method is more like a system-method, not an Account's responsibility
	* This violates SRP because the Account is performing multiple actions that represent
	* different responsibility
	* NOW SOLVED
	* Transfer operation moved to a separate service class
   	  because it involves multiple accounts and represents
   	  a system-level operation.
	* */

}
