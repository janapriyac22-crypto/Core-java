class RouterExecutor{
	public static void main(String[] args){

		Router router1 = new Router(1,"TP-Link","White",3500.0,1200,"2.4/5GHz",true,"TP-Link",0.5,4,true,"China");
		router1.getRouterDetails();

		Router router2 = new Router();
		router2.getRouterDetails();

	}
}