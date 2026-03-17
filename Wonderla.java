class Wonderla {

	String parkLocation;
	int parkId;
	String city;
	LazyPool lazyPool;

	public Wonderla(String parkLocation, int parkId, String city, LazyPool lazyPool){
		this.parkLocation = parkLocation;
		this.parkId = parkId;
		this.city = city;
		this.lazyPool = lazyPool;
	}

	public void displayDetails(){

		System.out.println("Wonderla Location: " + parkLocation);
		System.out.println("Park Id: " + parkId);
		System.out.println("City: " + city);

		lazyPool.displayDetails();
		System.out.println("----------------------------");
	}
}