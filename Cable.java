class Cable{
	int cableId;
	String brand;
	String colour;
	double price;
	String type;
	int length;
	String connector;
	boolean fastCharge;
	String company;
	double weight;
	boolean flexible;
	String origin;

	public Cable(){
	}

	public Cable(int cableId,String brand,String colour,double price,String type,int length,String connector,boolean fastCharge,String company,double weight,boolean flexible,String origin){
		this.cableId = cableId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.type = type;
		this.length = length;
		this.connector = connector;
		this.fastCharge = fastCharge;
		this.company = company;
		this.weight = weight;
		this.flexible = flexible;
		this.origin = origin;
	}

	public void getCableDetails(){
		System.out.println(this.cableId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.type);
		System.out.println(this.length);
		System.out.println(this.connector);
		System.out.println(this.fastCharge);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.flexible);
		System.out.println(this.origin);
	}
}