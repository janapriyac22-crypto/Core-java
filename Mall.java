class Mall{

	String mallName;
	String location;
	int floors;
	Shop shop;

	public Mall(String mallName, String location, int floors, Shop shop){
		this.mallName = mallName;
		this.location = location;
		this.floors = floors;
		this.shop = shop;
	}

	public void displayDetails(){

		System.out.println("Mall Name: " + mallName);
		System.out.println("Location: " + location);
		System.out.println("Floors: " + floors);

		shop.displayDetails();
		System.out.println("---------------------------");
	}
}