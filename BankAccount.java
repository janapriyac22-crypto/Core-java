class BankAccount{
	private double balance;
	
	
	
	public double getBalance(){
	return balance;
	}
	
	public void credit(double amount){
	if(amount > 0){  
		balance = balance + amount;
	}else{
		System.out.println("Invalid amount");
	}
	}
	
	public void debit(double amount){
	if(amount <= balance){
		balance = balance - amount;
	}else{
		System.out.println("Insufficient balance");
	}
	}
}
	
	