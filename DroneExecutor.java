class DroneExecutor{
	public static void main(String[] args){

		Drone drone1 = new Drone(1,"DJI","White",95000.0,30,"4K",true,"DJI",1.4,5000,true,"China");
		drone1.getDroneDetails();

		Drone drone2 = new Drone();
		drone2.getDroneDetails();

	}
}