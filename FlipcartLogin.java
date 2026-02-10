class FlipcartLogin{
  public static void main(String[] args){
	getUserDetails("janapriyac22@gmail.com", "jaanu123");  
    
  }
  
  static void getUserDetails(String phoneOrEmail, String password){
	System.out.println("--Login--");
	System.out.println("the email of the user is:\n" + phoneOrEmail);
	System.out.println("the password of the user email is:\n" + password);
  }	
}