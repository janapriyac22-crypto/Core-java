class Company {

	String companyName;
	String location;
	int employees;
	Project project;

	public Company(String companyName, String location, int employees, Project project){
		this.companyName = companyName;
		this.location = location;
		this.employees = employees;
		this.project = project;
	}

	public void displayDetails(){

		System.out.println("Company Name: " + companyName);
		System.out.println("Location: " + location);
		System.out.println("Employees: " + employees);

		project.displayDetails();
		System.out.println("----------------------------");
	}
}