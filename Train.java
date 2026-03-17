class Train {

	String trainName;
	int trainNumber;
	String source;
	String destination;
	Boggiy boggiy;

	public Train(String trainName, int trainNumber, String source, String destination, Boggiy boggiy){
		this.trainName = trainName;
		this.trainNumber = trainNumber;
		this.source = source;
		this.destination = destination;
		this.boggiy = boggiy;
	}

	public void displayDetails(){

		System.out.println("Train Name: " + trainName);
		System.out.println("Train Number: " + trainNumber);
		System.out.println("Source: " + source);
		System.out.println("Destination: " + destination);

		boggiy.displayDetails();
		System.out.println("------------------------");
	}
}