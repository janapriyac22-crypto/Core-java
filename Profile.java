class Profile {

	int profileId;
	String name;
	String role;
	double experience;

	public Profile(int profileId, String name, String role, double experience){
		this.profileId = profileId;
		this.name = name;
		this.role = role;
		this.experience = experience;
	}

	public void displayDetails(){
		System.out.println("Profile Id: " + profileId);
		System.out.println("Name: " + name);
		System.out.println("Role: " + role);
		System.out.println("Experience (years): " + experience);
	}
}
