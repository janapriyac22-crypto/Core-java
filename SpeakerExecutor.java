class SpeakerExecutor{
	public static void main(String[] args){

		Speaker speaker1 = new Speaker(1,"JBL","Black",5000.0,20,"Bluetooth",true,"JBL",0.8,10,true,"USA");
		speaker1.getSpeakerDetails();

		Speaker speaker2 = new Speaker();
		speaker2.getSpeakerDetails();

	}
}