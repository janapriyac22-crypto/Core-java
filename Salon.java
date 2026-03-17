class Salon {

	String salonName;
	String location;
	int employees;
	Service service;

	public Salon(String salonName, String location, int employees, Service service){
		this.salonName = salonName;
		this.location = location;
		this.employees = employees;
		this.service = service;
	}

	public void displayDetails(){

		System.out.println("Salon Name: " + salonName);
		System.out.println("Location: " + location);
		System.out.println("Employees: " + employees);

		service.displayDetails();
		System.out.println("----------------------------");
	}
}