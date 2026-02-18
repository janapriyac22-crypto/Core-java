class EatSureExecutor{
	public static void main(String[] pizza){
		String foodName = "Singapore Noodles";
		double rate = EatSure.search(foodName);
		System.out.println("the price of" + foodName + " is:" + rate);
	}
}