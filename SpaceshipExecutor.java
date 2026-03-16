class SpaceshipExecutor{
	public static void main(String[] args){

		Spaceship s1 = new Spaceship(1,"Orion","White",5000000.0,6,"Ion",true,"NASA",20000.0,40000,true,"USA");
		s1.getSpaceshipDetails();

		Spaceship s2 = new Spaceship();
		s2.getSpaceshipDetails();
	}
}