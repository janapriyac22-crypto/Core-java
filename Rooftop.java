class Rooftop{
	int rooftopId;
	String material;
	String colour;
	double price;
	int area;
	String company;
	boolean waterproof;
	String location;
	double weight;
	int height;
	boolean insulated;
	String country;

	public Rooftop(){
	}

	public Rooftop(int rooftopId,String material,String colour,double price,int area,String company,boolean waterproof,String location,double weight,int height,boolean insulated,String country){
		this.rooftopId = rooftopId;
		this.material = material;
		this.colour = colour;
		this.price = price;
		this.area = area;
		this.company = company;
		this.waterproof = waterproof;
		this.location = location;
		this.weight = weight;
		this.height = height;
		this.insulated = insulated;
		this.country = country;
	}

	public void getRooftopDetails(){
		System.out.println(this.rooftopId);
		System.out.println(this.material);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.area);
		System.out.println(this.company);
		System.out.println(this.waterproof);
		System.out.println(this.location);
		System.out.println(this.weight);
		System.out.println(this.height);
		System.out.println(this.insulated);
		System.out.println(this.country);
	}
}