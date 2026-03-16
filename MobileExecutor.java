class MobileExecutor{
	public static void main(String[] args){

		Mobile mobile1 = new Mobile(1,"Samsung","Black",25000.0,8,"Snapdragon",true,"Samsung",0.19,128,true,"South Korea");
		mobile1.getMobileDetails();

		Mobile mobile2 = new Mobile();
		mobile2.getMobileDetails();

	}
}