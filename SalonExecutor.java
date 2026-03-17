class SalonExecutor {

	public static void main(String[] args){

		Service s1 = new Service(1,"Haircut","Hair",300);
		Salon sl1 = new Salon("Naturals","Bangalore",20,s1);

		Service s2 = new Service(2,"Facial","Skin",800);
		Salon sl2 = new Salon("Green Trends","Chennai",15,s2);

		Service s3 = new Service(3,"Hair Spa","Hair",1200);
		Salon sl3 = new Salon("Lakme Salon","Mumbai",25,s3);

		Service s4 = new Service(4,"Manicure","Nails",500);
		Salon sl4 = new Salon("Jawed Habib","Delhi",18,s4);

		Service s5 = new Service(5,"Pedicure","Nails",600);
		Salon sl5 = new Salon("VLCC","Hyderabad",22,s5);

		Service s6 = new Service(6,"Service6","Category6",100);
		Salon sl6 = new Salon("Salon6","City6",10,s6);

		Service s7 = new Service(7,"Service7","Category7",150);
		Salon sl7 = new Salon("Salon7","City7",11,s7);

		Service s8 = new Service(8,"Service8","Category8",200);
		Salon sl8 = new Salon("Salon8","City8",12,s8);

		Service s9 = new Service(9,"Service9","Category9",250);
		Salon sl9 = new Salon("Salon9","City9",13,s9);

		Service s10 = new Service(10,"Service10","Category10",300);
		Salon sl10 = new Salon("Salon10","City10",14,s10);

		Service s11 = new Service(11,"Service11","Category11",350);
		Salon sl11 = new Salon("Salon11","City11",15,s11);

		Service s12 = new Service(12,"Service12","Category12",400);
		Salon sl12 = new Salon("Salon12","City12",16,s12);

		Service s13 = new Service(13,"Service13","Category13",450);
		Salon sl13 = new Salon("Salon13","City13",17,s13);

		Service s14 = new Service(14,"Service14","Category14",500);
		Salon sl14 = new Salon("Salon14","City14",18,s14);

		Service s15 = new Service(15,"Service15","Category15",550);
		Salon sl15 = new Salon("Salon15","City15",19,s15);

		Service s16 = new Service(16,"Service16","Category16",600);
		Salon sl16 = new Salon("Salon16","City16",20,s16);

		Service s17 = new Service(17,"Service17","Category17",650);
		Salon sl17 = new Salon("Salon17","City17",21,s17);

		Service s18 = new Service(18,"Service18","Category18",700);
		Salon sl18 = new Salon("Salon18","City18",22,s18);

		Service s19 = new Service(19,"Service19","Category19",750);
		Salon sl19 = new Salon("Salon19","City19",23,s19);

		Service s20 = new Service(20,"Service20","Category20",800);
		Salon sl20 = new Salon("Salon20","City20",24,s20);


		sl1.displayDetails();
		sl2.displayDetails();
		sl3.displayDetails();
		sl4.displayDetails();
		sl5.displayDetails();
		sl6.displayDetails();
		sl7.displayDetails();
		sl8.displayDetails();
		sl9.displayDetails();
		sl10.displayDetails();
		sl11.displayDetails();
		sl12.displayDetails();
		sl13.displayDetails();
		sl14.displayDetails();
		sl15.displayDetails();
		sl16.displayDetails();
		sl17.displayDetails();
		sl18.displayDetails();
		sl19.displayDetails();
		sl20.displayDetails();
	}
}