class Speaker{
	int speakerId;
	String brand;
	String colour;
	double price;
	int powerOutput;
	String connectivity;
	boolean bluetooth;
	String company;
	double weight;
	int batteryLife;
	boolean waterproof;
	String country;

	public Speaker(){
	}

	public Speaker(int speakerId,String brand,String colour,double price,int powerOutput,String connectivity,boolean bluetooth,String company,double weight,int batteryLife,boolean waterproof,String country){
		this.speakerId = speakerId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.powerOutput = powerOutput;
		this.connectivity = connectivity;
		this.bluetooth = bluetooth;
		this.company = company;
		this.weight = weight;
		this.batteryLife = batteryLife;
		this.waterproof = waterproof;
		this.country = country;
	}

	public void getSpeakerDetails(){
		System.out.println(this.speakerId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.powerOutput);
		System.out.println(this.connectivity);
		System.out.println(this.bluetooth);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.batteryLife);
		System.out.println(this.waterproof);
		System.out.println(this.country);
	}
}