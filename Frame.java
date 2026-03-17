class Frame {

	int frameId;
	String frameType;
	String material;
	double price;

	public Frame(int frameId, String frameType, String material, double price){
		this.frameId = frameId;
		this.frameType = frameType;
		this.material = material;
		this.price = price;
	}

	public void displayDetails(){
		System.out.println("Frame Id: " + frameId);
		System.out.println("Frame Type: " + frameType);
		System.out.println("Material: " + material);
		System.out.println("Price: " + price);
	}
}