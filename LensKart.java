class LensKart {

	String storeName;
	String location;
	int storeId;
	Frame frame;

	public LensKart(String storeName, String location, int storeId, Frame frame){
		this.storeName = storeName;
		this.location = location;
		this.storeId = storeId;
		this.frame = frame;
	}

	public void displayDetails(){

		System.out.println("Store Name: " + storeName);
		System.out.println("Location: " + location);
		System.out.println("Store Id: " + storeId);

		frame.displayDetails();
		System.out.println("----------------------------");
	}
}