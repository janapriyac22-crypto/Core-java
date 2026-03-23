class BankAccountRunner{

	public static void main(String[] args){
	
	BankAccount bankAccount = new SavingsAccount();
	
	double availableBalance = bankAccount.getBalance();
	System.out.println("Current balance is: " + availableBalance);
	
	bankAccount.credit(890.00);
	availableBalance = bankAccount.getBalance();
	System.out.println("Current balance after crediting is: " + availableBalance);
	
	bankAccount.debit(200.00);
	availableBalance = bankAccount.getBalance();
	System.out.println("Current balance after debiting is: " + availableBalance);
	}
}
	