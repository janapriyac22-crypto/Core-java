class Hardware {

	int hardwareId;
	String hardwareName;
	String brand;
	double price;

	public Hardware(int hardwareId, String hardwareName, String brand, double price){
		this.hardwareId = hardwareId;
		this.hardwareName = hardwareName;
		this.brand = brand;
		this.price = price;
	}

	public void displayDetails(){
		System.out.println("Hardware Id: " + hardwareId);
		System.out.println("Hardware Name: " + hardwareName);
		System.out.println("Brand: " + brand);
		System.out.println("Price: " + price);
	}
}