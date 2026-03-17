class Shop{

	int shopId;
	String shopName;
	String category;
	double rent;

	public Shop(int shopId, String shopName, String category, double rent){
		this.shopId = shopId;
		this.shopName = shopName;
		this.category = category;
		this.rent = rent;
	}

	public void displayDetails(){
		System.out.println("Shop Id: " + shopId);
		System.out.println("Shop Name: " + shopName);
		System.out.println("Category: " + category);
		System.out.println("Rent: " + rent);
	}
}

