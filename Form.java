class Form {

	int formId;
	String formName;
	String origin;
	String costume;

	public Form(int formId, String formName, String origin, String costume){
		this.formId = formId;
		this.formName = formName;
		this.origin = origin;
		this.costume = costume;
	}

	public void displayDetails(){
		System.out.println("Form Id: " + formId);
		System.out.println("Form Name: " + formName);
		System.out.println("Origin: " + origin);
		System.out.println("Costume: " + costume);
	}
}