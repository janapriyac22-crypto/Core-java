class Boggiy {

	int boggiyNumber;
	String boggiyType;
	int seats;
	String color;

	public Boggiy(int boggiyNumber, String boggiyType, int seats, String color){
		this.boggiyNumber = boggiyNumber;
		this.boggiyType = boggiyType;
		this.seats = seats;
		this.color = color;
	}

	public void displayDetails(){
		System.out.println("Boggiy Number: " + boggiyNumber);
		System.out.println("Boggiy Type: " + boggiyType);
		System.out.println("Seats: " + seats);
		System.out.println("Color: " + color);
	}
}