class CellPhoneExecutor{
   public static void main(String[] args){  //main method is the caller
	String contactName = "vijay";
		long any = CellPhone.getContactNumber(contactName);
		System.out.println("the contact no of " + contactName +  "is:" + any);
	}
}