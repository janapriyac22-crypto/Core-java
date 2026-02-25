class FaceBookAccount{
	static String firstName;
	static String lastName;
	static String dob;
	static String gender;
	
	
	public static boolean accountCreation(String fName, String lName, String dateOfBirth, String gName){
	 boolean isAccountCreated = false;
	 boolean isFNameValid = false;
	 boolean isLNameValid = false;
	 boolean isDateOfBirthValid = false;
	 boolean isGnameValid = false;
	 
	 if(fName != null && !fName.isEmpty()){
		System.out.println("First name is not null and not empty");
		firstName = fName;
		isFNameValid = true;
	 }else{
		System.out.println("First name is not valid");
	 }
	  
     if(lName != null && !lName.isEmpty()){
		System.out.println("Last name is not null and not empty");
		lastName = lName;
		isLNameValid = true;
	 }else{
		System.out.println("Last name is not valid");
	 }
	 
	 if(dateOfBirth != null && !dateOfBirth.isEmpty()){
		System.out.println("Date of birth is not null and not empty");
		dob = dateOfBirth;
		isDateOfBirthValid = true;
	 }else{
		System.out.println("Date of birth is not valid");
	 }
	 
	 if(gName != null && !gName.isEmpty()){
		System.out.println(" Gender is bot null and not empty");
		gender = gName;
		isGnameValid = true;
	 }else{
		System.out.println("Gender is not valid");
	 }
	 
	 if(isFNameValid == true && isLNameValid == true && isDateOfBirthValid == true && isGnameValid == true){
	 }
	return isAccountCreated;
}

	public static void getAccountDetails(){
	System.out.println("the details of the user are:");
	System.out.println("fist name of the user is:" + firstName);
	System.out.println("LAST name of the user is:" + lastName);
	System.out.println("date of birth of the user is:" + dob);
	System.out.println("gender of the user is:" + gender);
	return;
	}
}