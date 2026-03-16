class WatchExecutor{
	public static void main(String[] args){

		Watch watch1 = new Watch(1,"Fossil","Brown",12000.0,"Analog",true,"Fossil",0.2,"Leather",false,"Round","USA");
		watch1.getWatchDetails();

		Watch watch2 = new Watch();
		watch2.getWatchDetails();

	}
}