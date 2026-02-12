class Mixer{

	// ref
	static boolean isconnected;

	static boolean onOrOff(){
	
	if(isconnected == false){
		isconnected = true;
		System.out.println(" the mixer is turned on");
	}else if(isconnected == true){
			isconnected = false;
			System.out.println(" the mixer is turned off");
	}
	
		
		
	return isconnected;
	
	
    }
}
	
	