class SnapchatLogin{
  public static void main(String[] args){
	getUserDetails("janapriyac22@gmail.com", "jaanu123");

  }
  
  static void getUserDetails(String userNameOrEmail,  String password){
	System.out.println("Log in to Snapchat");
	System.out.println("the email of the user is:\n" + userNameOrEmail);
	System.out.println("the password of the user email is:\n" + password);
	System.out.println("Forgot Password?");  
  }
}
