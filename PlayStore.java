class PlayStore {

	String developer;
	String country;
	int totalDownloads;
	Application application;

	public PlayStore(String developer, String country, int totalDownloads, Application application){
		this.developer = developer;
		this.country = country;
		this.totalDownloads = totalDownloads;
		this.application = application;
	}

	public void displayDetails(){

		System.out.println("Developer: " + developer);
		System.out.println("Country: " + country);
		System.out.println("Total Downloads: " + totalDownloads);

		application.displayDetails();
		System.out.println("-----------------------------");
	}
}