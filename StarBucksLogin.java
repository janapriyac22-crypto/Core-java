class StarBucksLogin{
  public static void main(String[] args){
	  
	getUserDetails("Janapriya", "C", "janapriyac22@gmail.com", "jaanu123", 1234);
  
  }
  
  static void getUserDetails( String firstName, String lastName, String emailAddress, String password, int posstalCode){
	System.out.println("--Welcome to Starbucks----");
	System.out.println("the first name of the user is:\n" + firstName);
	System.out.println("the last name of the user is:\n" + lastName);
	System.out.println("the email of the user is:\n" + emailAddress);
	System.out.println("the password of the user email is:\n" + password);
	System.out.println("Postalcode is:" + posstalCode);  
  }
}