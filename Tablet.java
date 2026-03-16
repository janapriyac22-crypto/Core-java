class Tablet{
	int tabletId;
	String brand;
	String colour;
	double price;
	int ram;
	String processor;
	boolean stylusSupport;
	String company;
	double weight;
	int storage;
	boolean wifi;
	String country;

	public Tablet(){
	}

	public Tablet(int tabletId,String brand,String colour,double price,int ram,String processor,boolean stylusSupport,String company,double weight,int storage,boolean wifi,String country){
		this.tabletId = tabletId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.ram = ram;
		this.processor = processor;
		this.stylusSupport = stylusSupport;
		this.company = company;
		this.weight = weight;
		this.storage = storage;
		this.wifi = wifi;
		this.country = country;
	}

	public void getTabletDetails(){
		System.out.println(this.tabletId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.ram);
		System.out.println(this.processor);
		System.out.println(this.stylusSupport);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.storage);
		System.out.println(this.wifi);
		System.out.println(this.country);
	}
}