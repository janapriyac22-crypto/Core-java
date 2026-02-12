class Fan{

	static boolean isTurnedOn;

	static boolean onOrOff(){
	
	if(isTurnedOn == false){
		isTurnedOn = true;
		System.out.println(" the fan is turned on");
	}else if(isTurnedOn == true){
			isTurnedOn = false;
			System.out.println(" the fan is turned off");
	}
	
		
		
	return isTurnedOn;
	
	
    }
}