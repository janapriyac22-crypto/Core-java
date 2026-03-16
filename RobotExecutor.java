class RobotExecutor{
	public static void main(String[] args){

		Robot r1 = new Robot(1,"Atlas","Silver",100000.0,"Humanoid",true,"Boston Dynamics",80.0,10,true,"Alloy","USA");
		r1.getRobotDetails();

		Robot r2 = new Robot();
		r2.getRobotDetails();
	}
}