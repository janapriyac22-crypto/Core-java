class Formula1 {

	String teamName;
	int carNumber;
	String driverName;
	Franchise franchise;

	public Formula1(String teamName, int carNumber, String driverName, Franchise franchise){
		this.teamName = teamName;
		this.carNumber = carNumber;
		this.driverName = driverName;
		this.franchise = franchise;
	}

	public void displayDetails(){

		System.out.println("Team Name: " + teamName);
		System.out.println("Car Number: " + carNumber);
		System.out.println("Driver Name: " + driverName);

		franchise.displayDetails();
		System.out.println("----------------------");
	}
}