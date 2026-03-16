class Mobile{
	int mobileId;
	String brand;
	String colour;
	double price;
	int ram;
	String processor;
	boolean fingerprint;
	String company;
	double weight;
	int storage;
	boolean fastCharging;
	String country;

	public Mobile(){
	}

	public Mobile(int mobileId,String brand,String colour,double price,int ram,String processor,boolean fingerprint,String company,double weight,int storage,boolean fastCharging,String country){
		this.mobileId = mobileId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.ram = ram;
		this.processor = processor;
		this.fingerprint = fingerprint;
		this.company = company;
		this.weight = weight;
		this.storage = storage;
		this.fastCharging = fastCharging;
		this.country = country;
	}

	public void getMobileDetails(){
		System.out.println(this.mobileId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.ram);
		System.out.println(this.processor);
		System.out.println(this.fingerprint);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.storage);
		System.out.println(this.fastCharging);
		System.out.println(this.country);
	}
}