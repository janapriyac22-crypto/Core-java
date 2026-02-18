class SwiggyExecutor{
	public static void main(String[] food){
		String foodName = "Paneer Wrap";
		double rate = Swiggy.search(foodName);
		System.out.println("the price of" + foodName + " is:" + rate);
	}
}