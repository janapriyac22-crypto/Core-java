class Hotel{
  public static void main(String[] res){
	String name = " Udupi Hotel";
	String ownwer = "Lakshmi";
	String address = "Rajajinagar";
	String branches[] = {"Jp nagar","Kengeri","Vijaynagar"};
	String managers[] = {"Shreeya", "Deepika", "Chithra","GA"};
	int branchsize = branches.length;
	int managersize = managers.length;
	
	System.out.println("The name of the hotel is:" + name);
	System.out.println("The owner of the + name + manager is:" + ownwer);
	System.out.println("The addressof the hotel is :" + address);
	
	System.out.println("the no of branches are:" + branchsize);
	for(String branch : branches){
	  System.out.println(branch);
	}
	
	System.out.println("the no of managers in the hotel are:" + managersize);
	for(String manager : managers){
	  System.out.println(manager);
	}
  }
}
	  
	