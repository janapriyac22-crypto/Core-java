class Museum {

	String museumName;
	String location;
	int establishedYear;
	Diamond diamond;

	public Museum(String museumName, String location, int establishedYear, Diamond diamond){
		this.museumName = museumName;
		this.location = location;
		this.establishedYear = establishedYear;
		this.diamond = diamond;
	}

	public void displayDetails(){

		System.out.println("Museum Name: " + museumName);
		System.out.println("Location: " + location);
		System.out.println("Established Year: " + establishedYear);

		diamond.displayDetails();
		System.out.println("----------------------------");
	}
}