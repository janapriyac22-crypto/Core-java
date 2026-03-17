class Universe {

	String universeName;
	int galaxies;
	String discoveredBy;
	Earth earth;

	public Universe(String universeName, int galaxies, String discoveredBy, Earth earth){
		this.universeName = universeName;
		this.galaxies = galaxies;
		this.discoveredBy = discoveredBy;
		this.earth = earth;
	}

	public void displayDetails(){

		System.out.println("Universe Name: " + universeName);
		System.out.println("No of Galaxies: " + galaxies);
		System.out.println("Discovered By: " + discoveredBy);

		earth.displayDetails();
		System.out.println("----------------------------");
	}
}