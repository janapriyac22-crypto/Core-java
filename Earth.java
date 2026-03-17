class Earth {

	int earthId;
	String continent;
	double area;
	int population;

	public Earth(int earthId, String continent, double area, int population){
		this.earthId = earthId;
		this.continent = continent;
		this.area = area;
		this.population = population;
	}

	public void displayDetails(){
		System.out.println("Earth Id: " + earthId);
		System.out.println("Continent: " + continent);
		System.out.println("Area: " + area);
		System.out.println("Population: " + population);
	}
}