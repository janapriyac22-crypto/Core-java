class Franchise {

	int franchiseId;
	String franchiseName;
	String country;
	double budget;

	public Franchise(int franchiseId, String franchiseName, String country, double budget){
		this.franchiseId = franchiseId;
		this.franchiseName = franchiseName;
		this.country = country;
		this.budget = budget;
	}

	public void displayDetails(){
		System.out.println("Franchise Id: " + franchiseId);
		System.out.println("Franchise Name: " + franchiseName);
		System.out.println("Country: " + country);
		System.out.println("Budget: " + budget);
	}
}