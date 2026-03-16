class Satellite{
	int satelliteId;
	String name;
	String colour;
	double price;
	String orbitType;
	boolean communication;
	String company;
	double weight;
	int launchYear;
	boolean solarPowered;
	String missionType;
	String country;

	public Satellite(){
	}

	public Satellite(int satelliteId,String name,String colour,double price,String orbitType,boolean communication,String company,double weight,int launchYear,boolean solarPowered,String missionType,String country){
		this.satelliteId = satelliteId;
		this.name = name;
		this.colour = colour;
		this.price = price;
		this.orbitType = orbitType;
		this.communication = communication;
		this.company = company;
		this.weight = weight;
		this.launchYear = launchYear;
		this.solarPowered = solarPowered;
		this.missionType = missionType;
		this.country = country;
	}

	public void getSatelliteDetails(){
		System.out.println(this.satelliteId);
		System.out.println(this.name);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.orbitType);
		System.out.println(this.communication);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.launchYear);
		System.out.println(this.solarPowered);
		System.out.println(this.missionType);
		System.out.println(this.country);
	}
}