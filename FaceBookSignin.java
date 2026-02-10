class FaceBookSignin{
  public static void main(String[] args){
	  
	getUserDetails("janapriyac22@gmail.com", "jaanu123");  
	
  }
  
  static void getUserDetails(String mobileNumberOrEmail, String password){
	System.out.println("the email of the user is:" + mobileNumberOrEmail);
	System.out.println("the password of the user email is:" + password);
	System.out.println("Forgot Password?");
	System.out.println("Create new account");
  }	
}
