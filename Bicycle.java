class Bicycle{
	int bicycleId;
	String brand;
	String colour;
	double price;
	int gearCount;
	String type;
	boolean discBrake;
	String company;
	double weight;
	int wheelSize;
	boolean suspension;
	String country;

	public Bicycle(){
	}

	public Bicycle(int bicycleId,String brand,String colour,double price,int gearCount,String type,boolean discBrake,String company,double weight,int wheelSize,boolean suspension,String country){
		this.bicycleId = bicycleId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.gearCount = gearCount;
		this.type = type;
		this.discBrake = discBrake;
		this.company = company;
		this.weight = weight;
		this.wheelSize = wheelSize;
		this.suspension = suspension;
		this.country = country;
	}

	public void getBicycleDetails(){
		System.out.println(this.bicycleId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.gearCount);
		System.out.println(this.type);
		System.out.println(this.discBrake);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.wheelSize);
		System.out.println(this.suspension);
		System.out.println(this.country);
	}
}