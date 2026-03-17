class Dance {

	String danceName;
	String dancerName;
	int duration;
	Form form;

	public Dance(String danceName, String dancerName, int duration, Form form){
		this.danceName = danceName;
		this.dancerName = dancerName;
		this.duration = duration;
		this.form = form;
	}

	public void displayDetails(){

		System.out.println("Dance Name: " + danceName);
		System.out.println("Dancer Name: " + dancerName);
		System.out.println("Duration: " + duration + " minutes");

		form.displayDetails();
		System.out.println("-------------------------");
	}
}