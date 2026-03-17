class PC {

	String pcName;
	String processor;
	int ram;
	Hardware hardware;

	public PC(String pcName, String processor, int ram, Hardware hardware){
		this.pcName = pcName;
		this.processor = processor;
		this.ram = ram;
		this.hardware = hardware;
	}

	public void displayDetails(){

		System.out.println("PC Name: " + pcName);
		System.out.println("Processor: " + processor);
		System.out.println("RAM: " + ram + " GB");

		hardware.displayDetails();
		System.out.println("--------------------------");
	}
}