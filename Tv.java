class Tv {

	String brand;
	int size;
	double price;
	Channel channel;

	public Tv(String brand, int size, double price, Channel channel){
		this.brand = brand;
		this.size = size;
		this.price = price;
		this.channel = channel;
	}

	public void displayDetails(){

		System.out.println("TV Brand: " + brand);
		System.out.println("Size (inches): " + size);
		System.out.println("Price: " + price);

		channel.displayDetails();
		System.out.println("----------------------------");
	}
}