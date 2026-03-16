class Telescope{
	int telescopeId;
	String brand;
	String colour;
	double price;
	int magnification;
	String lensType;
	boolean tripod;
	String company;
	double weight;
	int focalLength;
	boolean portable;
	String country;

	public Telescope(){
	}

	public Telescope(int telescopeId,String brand,String colour,double price,int magnification,String lensType,boolean tripod,String company,double weight,int focalLength,boolean portable,String country){
		this.telescopeId = telescopeId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.magnification = magnification;
		this.lensType = lensType;
		this.tripod = tripod;
		this.company = company;
		this.weight = weight;
		this.focalLength = focalLength;
		this.portable = portable;
		this.country = country;
	}

	public void getTelescopeDetails(){
		System.out.println(this.telescopeId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.magnification);
		System.out.println(this.lensType);
		System.out.println(this.tripod);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.focalLength);
		System.out.println(this.portable);
		System.out.println(this.country);
	}
}