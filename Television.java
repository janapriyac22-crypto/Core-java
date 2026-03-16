class Television{
	int televisionId;
	String brand;
	String colour;
	double price;
	int screenSize;
	String displayType;
	boolean smartTV;
	String company;
	double weight;
	int hdmiPorts;
	boolean wifi;
	String country;

	public Television(){
	}

	public Television(int televisionId,String brand,String colour,double price,int screenSize,String displayType,boolean smartTV,String company,double weight,int hdmiPorts,boolean wifi,String country){
		this.televisionId = televisionId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.screenSize = screenSize;
		this.displayType = displayType;
		this.smartTV = smartTV;
		this.company = company;
		this.weight = weight;
		this.hdmiPorts = hdmiPorts;
		this.wifi = wifi;
		this.country = country;
	}

	public void getTelevisionDetails(){
		System.out.println(this.televisionId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.screenSize);
		System.out.println(this.displayType);
		System.out.println(this.smartTV);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.hdmiPorts);
		System.out.println(this.wifi);
		System.out.println(this.country);
	}
}