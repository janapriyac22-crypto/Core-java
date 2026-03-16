class Router{
	int routerId;
	String brand;
	String colour;
	double price;
	int speed;
	String frequency;
	boolean dualBand;
	String company;
	double weight;
	int antennaCount;
	boolean wifi6;
	String country;

	public Router(){
	}

	public Router(int routerId,String brand,String colour,double price,int speed,String frequency,boolean dualBand,String company,double weight,int antennaCount,boolean wifi6,String country){
		this.routerId = routerId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.speed = speed;
		this.frequency = frequency;
		this.dualBand = dualBand;
		this.company = company;
		this.weight = weight;
		this.antennaCount = antennaCount;
		this.wifi6 = wifi6;
		this.country = country;
	}

	public void getRouterDetails(){
		System.out.println(this.routerId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.speed);
		System.out.println(this.frequency);
		System.out.println(this.dualBand);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.antennaCount);
		System.out.println(this.wifi6);
		System.out.println(this.country);
	}
}