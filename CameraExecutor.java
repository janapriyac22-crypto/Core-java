class CameraExecutor{
	public static void main(String[] args){

		Camera camera1 = new Camera(1,"Canon","Black",55000.0,24,"Wide Angle",true,"Canon",1.2,10,true,"Japan");
		camera1.getCameraDetails();

		Camera camera2 = new Camera();
		camera2.getCameraDetails();

	}
}