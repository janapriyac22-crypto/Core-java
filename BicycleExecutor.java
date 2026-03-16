class BicycleExecutor{
	public static void main(String[] args){

		Bicycle bicycle1 = new Bicycle(1,"Hero","Red",8000.0,21,"Mountain",true,"Hero",14.5,26,true,"India");
		bicycle1.getBicycleDetails();

		Bicycle bicycle2 = new Bicycle();
		bicycle2.getBicycleDetails();

	}
}