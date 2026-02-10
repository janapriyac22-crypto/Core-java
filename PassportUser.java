class PassportUser{
	static int dcdrLocation = 5 ;
  public static void main(String[] args){
	getUserDetails(5, "Janapriya c", "janapriyac22@gmail.com", true, "Jaanu123", "Password");
	
  }
  
  static void getUserDetails( int dcdrLocation, String fullName, String email, boolean emailLoginSame, String password, String registrationAuthmethod){
	System.out.println("the User Details are:");
	System.out.println("the dcdr location is:" + dcdrLocation);
	System.out.println("the user full name is:" + fullName);
	System.out.println("the user email address is:" + email);
	System.out.println("the user email password is:" + password);
	System.out.println("the user email login same?:" + emailLoginSame);
	System.out.println("the user registration authentication method is:" + registrationAuthmethod);  
	  
  }
}