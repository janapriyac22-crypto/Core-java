class UberEatsExecutor{
	public static void main(String[] pizza){
		String foodName = "Paneer Jumbo Meal";
		double rate = UberEats.search(foodName);
		System.out.println("the price of" + foodName + " is:" + rate);
	}
}