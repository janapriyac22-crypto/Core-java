class Laptop{
	int laptopId;
	String brand;
	String colour;
	double price;
	int ram;
	String processor;
	boolean touchscreen;
	String company;
	double weight;
	int storage;
	boolean backlitKeyboard;
	String country;

	public Laptop(){
	}

	public Laptop(int laptopId,String brand,String colour,double price,int ram,String processor,boolean touchscreen,String company,double weight,int storage,boolean backlitKeyboard,String country){
		this.laptopId = laptopId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.ram = ram;
		this.processor = processor;
		this.touchscreen = touchscreen;
		this.company = company;
		this.weight = weight;
		this.storage = storage;
		this.backlitKeyboard = backlitKeyboard;
		this.country = country;
	}

	public void getLaptopDetails(){
		System.out.println(this.laptopId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.ram);
		System.out.println(this.processor);
		System.out.println(this.touchscreen);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.storage);
		System.out.println(this.backlitKeyboard);
		System.out.println(this.country);
	}
}