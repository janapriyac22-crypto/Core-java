class RooftopExecutor{
	public static void main(String[] args){

		Rooftop rooftop1 = new Rooftop(1,"Concrete","Grey",15000.0,200,"ACC",true,"Bangalore",500.0,30,true,"India");
		rooftop1.getRooftopDetails();

		Rooftop rooftop2 = new Rooftop();
		rooftop2.getRooftopDetails();

	}
}