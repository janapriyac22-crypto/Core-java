class Gun{

	int gunId;
	String gunName;
	String type;
	String spread;     
	String firingMode;
	boolean isGrip;
	double weight;
	
	public Gun(int gunId, String gunName, String type, String spread, String fireMode, boolean isGrip, double weight){
		this.gunId = gunId;
		this.gunName = gunName;
		this.type = type;
		this.spread = spread;
		this.firingMode = firingMode;
		this.isGrip = isGrip;
		this.weight = weight;
	}
}