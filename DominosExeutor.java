class DominosExecutor{
	public static void main(String[] pizza){
		String foodName = "Fresh Veggie Pizza";
		double rate = Dominos.search(foodName);
		System.out.println("the price of" + foodName + " is:" + rate);
	}
}