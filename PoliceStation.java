class PoliceStation {
  public static void main(String [] args){
	String name = "VIJAYNAGAR POLICE STATION";
	String inspector = "Vikram";
	String address = "Banglore";
	String departments[] = {"Traffic","Crime","Cyber","Women Safety"};
	String officers[] = {"Raaj","Anjan","Vijay","Dhanush"};

	System.out.println("The Police Station Name is :"+name);
	System.out.println("The Inspector Name is :"+inspector);
	System.out.println("The Address is :"+address);

	System.out.println("The Number of Departments is "+departments.length);
	for(String dept : departments){System.out.println(dept);}

	System.out.println("The Number of Officers are "+officers.length);
	for(String officer : officers){System.out.println(officer);}
  }
}
