class Watch{
	int watchId;
	String brand;
	String colour;
	double price;
	String type;
	boolean waterproof;
	String company;
	double weight;
	String strapMaterial;
	boolean smartWatch;
	String displayType;
	String country;

	public Watch(){
	}

	public Watch(int watchId,String brand,String colour,double price,String type,boolean waterproof,String company,double weight,String strapMaterial,boolean smartWatch,String displayType,String country){
		this.watchId = watchId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.type = type;
		this.waterproof = waterproof;
		this.company = company;
		this.weight = weight;
		this.strapMaterial = strapMaterial;
		this.smartWatch = smartWatch;
		this.displayType = displayType;
		this.country = country;
	}

	public void getWatchDetails(){
		System.out.println(this.watchId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.type);
		System.out.println(this.waterproof);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.strapMaterial);
		System.out.println(this.smartWatch);
		System.out.println(this.displayType);
		System.out.println(this.country);
	}
}