class Spaceship{
	int spaceshipId;
	String name;
	String colour;
	double price;
	int crewCapacity;
	String engineType;
	boolean reusable;
	String company;
	double weight;
	int maxSpeed;
	boolean autopilot;
	String country;

	public Spaceship(){
	}

	public Spaceship(int spaceshipId,String name,String colour,double price,int crewCapacity,String engineType,boolean reusable,String company,double weight,int maxSpeed,boolean autopilot,String country){
		this.spaceshipId = spaceshipId;
		this.name = name;
		this.colour = colour;
		this.price = price;
		this.crewCapacity = crewCapacity;
		this.engineType = engineType;
		this.reusable = reusable;
		this.company = company;
		this.weight = weight;
		this.maxSpeed = maxSpeed;
		this.autopilot = autopilot;
		this.country = country;
	}

	public void getSpaceshipDetails(){
		System.out.println(this.spaceshipId);
		System.out.println(this.name);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.crewCapacity);
		System.out.println(this.engineType);
		System.out.println(this.reusable);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.maxSpeed);
		System.out.println(this.autopilot);
		System.out.println(this.country);
	}
}