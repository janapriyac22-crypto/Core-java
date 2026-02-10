class SpotifySignIn{
  public static void main(String[] args){
	  
	getUserDetails("janapriya", "jaanu123",  true); 
	  
	
  }
  
  static void getUserDetails(String userName, String password, boolean staySignedIn){
	System.out.println("--- Spotify--");
	System.out.println("SIGN IN         SIGN UP");
	System.out.println("the username is:" + userName);
	System.out.println("the password is:" + password);
	System.out.println("Stay Signed In?:" + staySignedIn);
	System.out.println("Forgot Password?");
  }	
}