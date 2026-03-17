class TrainExecutor {

	public static void main(String[] args) {

		Boggiy b1 = new Boggiy(1,"Sleeper",72,"Blue");
		Train t1 = new Train("Express1",101,"Mysore","Bangalore",b1);

		Boggiy b2 = new Boggiy(2,"AC",60,"Red");
		Train t2 = new Train("Express2",102,"Delhi","Mumbai",b2);

		Boggiy b3 = new Boggiy(3,"General",90,"Green");
		Train t3 = new Train("Express3",103,"Chennai","Hyderabad",b3);

		Boggiy b4 = new Boggiy(4,"Sleeper",72,"Blue");
		Train t4 = new Train("Express4",104,"Pune","Goa",b4);

		Boggiy b5 = new Boggiy(5,"AC",60,"White");
		Train t5 = new Train("Express5",105,"Bangalore","Delhi",b5);

		Boggiy b6 = new Boggiy(6,"Sleeper",72,"Yellow");
		Train t6 = new Train("Express6",106,"Mumbai","Pune",b6);

		Boggiy b7 = new Boggiy(7,"General",100,"Green");
		Train t7 = new Train("Express7",107,"Hyderabad","Chennai",b7);

		Boggiy b8 = new Boggiy(8,"AC",60,"Red");
		Train t8 = new Train("Express8",108,"Kolkata","Delhi",b8);

		Boggiy b9 = new Boggiy(9,"Sleeper",72,"Blue");
		Train t9 = new Train("Express9",109,"Bangalore","Mysore",b9);

		Boggiy b10 = new Boggiy(10,"General",90,"Grey");
		Train t10 = new Train("Express10",110,"Delhi","Agra",b10);

		Boggiy b11 = new Boggiy(11,"Sleeper",72,"Blue");
		Train t11 = new Train("Express11",111,"Agra","Delhi",b11);

		Boggiy b12 = new Boggiy(12,"AC",60,"Red");
		Train t12 = new Train("Express12",112,"Goa","Pune",b12);

		Boggiy b13 = new Boggiy(13,"General",95,"Green");
		Train t13 = new Train("Express13",113,"Mumbai","Delhi",b13);

		Boggiy b14 = new Boggiy(14,"Sleeper",72,"Blue");
		Train t14 = new Train("Express14",114,"Mysore","Chennai",b14);

		Boggiy b15 = new Boggiy(15,"AC",60,"White");
		Train t15 = new Train("Express15",115,"Hyderabad","Bangalore",b15);

		Boggiy b16 = new Boggiy(16,"General",100,"Grey");
		Train t16 = new Train("Express16",116,"Chennai","Kolkata",b16);

		Boggiy b17 = new Boggiy(17,"Sleeper",72,"Blue");
		Train t17 = new Train("Express17",117,"Delhi","Jaipur",b17);

		Boggiy b18 = new Boggiy(18,"AC",60,"Red");
		Train t18 = new Train("Express18",118,"Jaipur","Delhi",b18);

		Boggiy b19 = new Boggiy(19,"General",90,"Green");
		Train t19 = new Train("Express19",119,"Pune","Mumbai",b19);

		Boggiy b20 = new Boggiy(20,"Sleeper",72,"Blue");
		Train t20 = new Train("Express20",120,"Bangalore","Goa",b20);

		t1.displayDetails();
		t2.displayDetails();
		t3.displayDetails();
		t4.displayDetails();
		t5.displayDetails();
		t6.displayDetails();
		t7.displayDetails();
		t8.displayDetails();
		t9.displayDetails();
		t10.displayDetails();
		t11.displayDetails();
		t12.displayDetails();
		t13.displayDetails();
		t14.displayDetails();
		t15.displayDetails();
		t16.displayDetails();
		t17.displayDetails();
		t18.displayDetails();
		t19.displayDetails();
		t20.displayDetails();
	}
}