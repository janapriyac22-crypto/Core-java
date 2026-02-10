class InstagramLogin{
  public static void main(String[] args){
	getUserDetails("janapriyac22@gmail.com", "jaanu123");  
  
  }
  
  static void getUserDetails(String phoneOrEmailOrusername, String password){
	System.out.println("-----Instagram----");
	System.out.println("the email of the user is:\n" + phoneOrEmailOrusername);
	System.out.println("the password of the user email is:\n" + password);
	System.out.println("Forgot your login details?");
	System.out.println("Or");
	System.out.println("Log in with Facebook");  
  }
}