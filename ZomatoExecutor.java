class ZomatoExecutor{
	public static void main(String[] price){
		String foodName = "Fruit Salad";
		double getprice = Zomato.search(foodName);
		System.out.println("the price of " +foodName+ " is:" + getprice);
	}
}