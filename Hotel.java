class Hotel{
	
	int hotelId;
	String hotelName;
	String[] branches;
	Floor floor;  //Custom type
	
	public Hotel(int hotelId, String hotelName, String[] branches, Floor floor){
	this.hotelId = hotelId;
	this.hotelName = hotelName;
	this.branches = branches;
	this.floor = floor;
	}
	
	public void getHospitalDetails(){
	this.floor.getFloorDetails();
	System.out.println("Hotel Id is: " + hotelId);
	System.out.println("Hotel Name is: " + hotelName);
	System.out.println("Hotel Branches are: ");
	for(String branch : branches){
		System.out.println(branch);
	}
	
	}
	
	
}


	
	
	