class Stepler{

	int steplerId;
	String brand;
	String color;
	
	public Stepler(){
	}
	
	public Stepler(int steplerId, String brand, String color){
	this.steplerId = steplerId;
	this.brand = brand;
	this.color = color;
	}
	
	public void getSteplerDetails(){
	System.out.println("-------------------------");	
	System.out.println("Stepler ID is:" + this.steplerId);
	System.out.println("Stepler brand is:" + this.brand);
	System.out.println("Stepler color is:" + this.color);
	}
}