class Ipl {

	String teamName;
	String captain;
	int trophies;
	Player player;

	public Ipl(String teamName, String captain, int trophies, Player player){
		this.teamName = teamName;
		this.captain = captain;
		this.trophies = trophies;
		this.player = player;
	}

	public void displayDetails(){

		System.out.println("Team Name: " + teamName);
		System.out.println("Captain: " + captain);
		System.out.println("Trophies Won: " + trophies);

		player.displayDetails();
		System.out.println("----------------------------");
	}
}