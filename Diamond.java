class Diamond {

	int diamondId;
	String diamondName;
	String color;
	double price;

	public Diamond(int diamondId, String diamondName, String color, double price){
		this.diamondId = diamondId;
		this.diamondName = diamondName;
		this.color = color;
		this.price = price;
	}

	public void displayDetails(){
		System.out.println("Diamond Id: " + diamondId);
		System.out.println("Diamond Name: " + diamondName);
		System.out.println("Color: " + color);
		System.out.println("Price: " + price);
	}
}