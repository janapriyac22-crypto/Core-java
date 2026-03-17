class LinkedIn {

	String companyName;
	String country;
	int totalUsers;
	Profile profile;

	public LinkedIn(String companyName, String country, int totalUsers, Profile profile){
		this.companyName = companyName;
		this.country = country;
		this.totalUsers = totalUsers;
		this.profile = profile;
	}

	public void displayDetails(){

		System.out.println("Platform: " + companyName);
		System.out.println("Country: " + country);
		System.out.println("Total Users: " + totalUsers);

		profile.displayDetails();
		System.out.println("----------------------------");
	}
}