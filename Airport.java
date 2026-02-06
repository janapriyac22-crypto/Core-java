class Airport{
  public static void main(String[] args){
	String airportName = "Kempegowda International Airport";
	String director = "MohanSingh";
	String location = "Banglore";
	String airlines[] = {"Indigo","Air India","Emirates","Vistara"};
	String staffs[] = {"Suraj","Raghu","Rakshitha","Hari"};

	System.out.println("The Airport Name is :"+airportName);
	System.out.println("The Director Name is :"+director);
	System.out.println("The Location is :"+location);

	System.out.println("The Number of Airlines is "+airlines.length);
	for(String airline : airlines){System.out.println(airline);}

	System.out.println("The Number of Staff are "+staffs.length);
	for(String staff : staffs){System.out.println(staff);}
  }
}
