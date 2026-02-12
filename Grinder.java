class Grinder{

	static boolean isTurnedOn;

	static boolean onOrOff(){
	
	if(isTurnedOn == false){
		isTurnedOn = true;
		System.out.println(" the grinder is turned on");
	}else if(isTurnedOn == true){
			isTurnedOn = false;
			System.out.println(" the grinder is turned off");
	}
	
	return isTurnedOn;
	}
}