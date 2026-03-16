class Robot{
	int robotId;
	String name;
	String colour;
	double price;
	String type;
	boolean aiEnabled;
	String company;
	double weight;
	int batteryLife;
	boolean voiceControl;
	String material;
	String country;

	public Robot(){
	}

	public Robot(int robotId,String name,String colour,double price,String type,boolean aiEnabled,String company,double weight,int batteryLife,boolean voiceControl,String material,String country){
		this.robotId = robotId;
		this.name = name;
		this.colour = colour;
		this.price = price;
		this.type = type;
		this.aiEnabled = aiEnabled;
		this.company = company;
		this.weight = weight;
		this.batteryLife = batteryLife;
		this.voiceControl = voiceControl;
		this.material = material;
		this.country = country;
	}

	public void getRobotDetails(){
		System.out.println(this.robotId);
		System.out.println(this.name);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.type);
		System.out.println(this.aiEnabled);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.batteryLife);
		System.out.println(this.voiceControl);
		System.out.println(this.material);
		System.out.println(this.country);
	}
}