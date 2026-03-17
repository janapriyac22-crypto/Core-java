class PCExecutor {

	public static void main(String[] args){

		Hardware h1 = new Hardware(1,"Keyboard","Logitech",1500);
		PC p1 = new PC("Dell PC","Intel i5",8,h1);

		Hardware h2 = new Hardware(2,"Mouse","HP",800);
		PC p2 = new PC("HP PC","Intel i7",16,h2);

		Hardware h3 = new Hardware(3,"Monitor","Samsung",12000);
		PC p3 = new PC("Lenovo PC","Intel i5",8,h3);

		Hardware h4 = new Hardware(4,"Motherboard","Asus",9000);
		PC p4 = new PC("Asus PC","Intel i9",32,h4);

		Hardware h5 = new Hardware(5,"SSD","Kingston",6000);
		PC p5 = new PC("Acer PC","Intel i5",16,h5);

		Hardware h6 = new Hardware(6,"RAM","Corsair",3500);
		PC p6 = new PC("MSI PC","AMD Ryzen 5",16,h6);

		Hardware h7 = new Hardware(7,"Graphics Card","Nvidia",25000);
		PC p7 = new PC("Gaming PC","AMD Ryzen 7",32,h7);

		Hardware h8 = new Hardware(8,"Cabinet","CoolerMaster",5000);
		PC p8 = new PC("Custom PC","Intel i7",16,h8);

		Hardware h9 = new Hardware(9,"Power Supply","Corsair",4000);
		PC p9 = new PC("Workstation PC","Intel Xeon",64,h9);

		Hardware h10 = new Hardware(10,"Cooling Fan","Deepcool",1500);
		PC p10 = new PC("Office PC","Intel i3",8,h10);

		Hardware h11 = new Hardware(11,"Hardware11","Brand11",1000);
		PC p11 = new PC("PC11","Processor11",8,h11);

		Hardware h12 = new Hardware(12,"Hardware12","Brand12",2000);
		PC p12 = new PC("PC12","Processor12",8,h12);

		Hardware h13 = new Hardware(13,"Hardware13","Brand13",3000);
		PC p13 = new PC("PC13","Processor13",16,h13);

		Hardware h14 = new Hardware(14,"Hardware14","Brand14",4000);
		PC p14 = new PC("PC14","Processor14",16,h14);

		Hardware h15 = new Hardware(15,"Hardware15","Brand15",5000);
		PC p15 = new PC("PC15","Processor15",32,h15);

		Hardware h16 = new Hardware(16,"Hardware16","Brand16",6000);
		PC p16 = new PC("PC16","Processor16",32,h16);

		Hardware h17 = new Hardware(17,"Hardware17","Brand17",7000);
		PC p17 = new PC("PC17","Processor17",8,h17);

		Hardware h18 = new Hardware(18,"Hardware18","Brand18",8000);
		PC p18 = new PC("PC18","Processor18",16,h18);

		Hardware h19 = new Hardware(19,"Hardware19","Brand19",9000);
		PC p19 = new PC("PC19","Processor19",8,h19);

		Hardware h20 = new Hardware(20,"Hardware20","Brand20",10000);
		PC p20 = new PC("PC20","Processor20",16,h20);


		p1.displayDetails();
		p2.displayDetails();
		p3.displayDetails();
		p4.displayDetails();
		p5.displayDetails();
		p6.displayDetails();
		p7.displayDetails();
		p8.displayDetails();
		p9.displayDetails();
		p10.displayDetails();
		p11.displayDetails();
		p12.displayDetails();
		p13.displayDetails();
		p14.displayDetails();
		p15.displayDetails();
		p16.displayDetails();
		p17.displayDetails();
		p18.displayDetails();
		p19.displayDetails();
		p20.displayDetails();
	}
}