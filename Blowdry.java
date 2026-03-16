class Blowdry{
	int blowdryId;
	String brand;
	String colour;
	double price;
	int power;
	String model;
	boolean ionic;
	String company;
	double weight;
	int speedLevels;
	boolean foldable;
	String country;

	public Blowdry(){
	}

	public Blowdry(int blowdryId,String brand,String colour,double price,int power,String model,boolean ionic,String company,double weight,int speedLevels,boolean foldable,String country){
		this.blowdryId = blowdryId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.power = power;
		this.model = model;
		this.ionic = ionic;
		this.company = company;
		this.weight = weight;
		this.speedLevels = speedLevels;
		this.foldable = foldable;
		this.country = country;
	}

	public void getBlowdryDetails(){
		System.out.println(this.blowdryId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.power);
		System.out.println(this.model);
		System.out.println(this.ionic);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.speedLevels);
		System.out.println(this.foldable);
		System.out.println(this.country);
	}
}