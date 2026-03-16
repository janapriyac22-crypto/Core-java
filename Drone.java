class Drone{
	int droneId;
	String brand;
	String colour;
	double price;
	int flightTime;
	String cameraQuality;
	boolean gps;
	String company;
	double weight;
	int range;
	boolean obstacleDetection;
	String country;

	public Drone(){
	}

	public Drone(int droneId,String brand,String colour,double price,int flightTime,String cameraQuality,boolean gps,String company,double weight,int range,boolean obstacleDetection,String country){
		this.droneId = droneId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.flightTime = flightTime;
		this.cameraQuality = cameraQuality;
		this.gps = gps;
		this.company = company;
		this.weight = weight;
		this.range = range;
		this.obstacleDetection = obstacleDetection;
		this.country = country;
	}

	public void getDroneDetails(){
		System.out.println(this.droneId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.flightTime);
		System.out.println(this.cameraQuality);
		System.out.println(this.gps);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.range);
		System.out.println(this.obstacleDetection);
		System.out.println(this.country);
	}
}