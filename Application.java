class Application {

	int appId;
	String appName;
	String category;
	double rating;

	public Application(int appId, String appName, String category, double rating){
		this.appId = appId;
		this.appName = appName;
		this.category = category;
		this.rating = rating;
	}

	public void displayDetails(){
		System.out.println("App Id: " + appId);
		System.out.println("App Name: " + appName);
		System.out.println("Category: " + category);
		System.out.println("Rating: " + rating);
	}
}