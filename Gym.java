class Gym {
 public static void main(String [] args){
	String name = "J P Fitness";
	String trainer = "Vinay";
	String address = "Vijaynagar";
	String equipments[] = {"Treadmill","Dumbbells","Stepmill","PullupBar"};
	String members[] = {"Jaanu","Amulya","Prajwal","Abhi"};

    System.out.println("The Gym Name is :"+name);
	System.out.println("The Trainer Name is :"+trainer);
	System.out.println("The Address is :"+address);
	
	System.out.println("The Number of Equipments is "+equipments.length);
	for(String equip : equipments){
		System.out.println(equip);
	}
	
	System.out.println("The Number of Members are "+members.length);
	for(String member : members){
		System.out.println(member);
	}
  }
}
