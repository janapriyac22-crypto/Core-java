class RailwayStation {
  public static void main(String[] args){
	String stationName = "Yeshwanthpura";
	String controller = "Chandru";
	String city = "Bangalore";
	String platforms[] = {"Platform1","Platform2","Platform3","Platform4"};
	String staffs[] = {"Ajay","Meghana","Sanjay","Karan"};
	System.out.println("The Railway Station Name is :"+stationName);
	System.out.println("The Controller Name is :"+controller);
	System.out.println("The City is :"+city);
	
	System.out.println("The Number of Platforms is "+platforms.length);
	for(String platform : platforms){System.out.println(platform);}
	
	System.out.println("The Number of Staff are "+staffs.length);
	for(String staff : staffs){System.out.println(staff);}
  }
}
