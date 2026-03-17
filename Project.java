class Project {

	int projectId;
	String projectName;
	String domain;
	double budget;

	public Project(int projectId, String projectName, String domain, double budget){
		this.projectId = projectId;
		this.projectName = projectName;
		this.domain = domain;
		this.budget = budget;
	}

	public void displayDetails(){
		System.out.println("Project Id: " + projectId);
		System.out.println("Project Name: " + projectName);
		System.out.println("Domain: " + domain);
		System.out.println("Budget: " + budget);
	}
}