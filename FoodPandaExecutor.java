class FoodPandaExecutor{
	public static void main(String[] pizza){
		String foodName = "Roti Curry Meal";
		double rate = FoodPanda.search(foodName);
		System.out.println("the price of" + foodName + " is:" + rate);
	}
}