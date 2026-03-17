class Service {

	int serviceId;
	String serviceName;
	String category;
	double price;

	public Service(int serviceId, String serviceName, String category, double price){
		this.serviceId = serviceId;
		this.serviceName = serviceName;
		this.category = category;
		this.price = price;
	}

	public void displayDetails(){
		System.out.println("Service Id: " + serviceId);
		System.out.println("Service Name: " + serviceName);
		System.out.println("Category: " + category);
		System.out.println("Price: " + price);
	}
}