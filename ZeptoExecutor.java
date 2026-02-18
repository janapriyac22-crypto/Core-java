class ZeptoExecutor{
	public static void main(String[] pizza){
		String foodName = "Fresh Papaya";
		double rate = Zepto.search(foodName);
		System.out.println("the price of" + foodName + " is:" + rate);
	}
}