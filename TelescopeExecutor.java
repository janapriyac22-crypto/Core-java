class TelescopeExecutor{
	public static void main(String[] args){

		Telescope t1 = new Telescope(1,"Celestron","Black",15000.0,200,"Reflector",true,"Celestron",3.5,700,true,"USA");
		t1.getTelescopeDetails();

		Telescope t2 = new Telescope();
		t2.getTelescopeDetails();
	}
}