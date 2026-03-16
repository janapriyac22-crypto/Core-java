class SatelliteExecutor{
	public static void main(String[] args){

		Satellite sat1 = new Satellite(1,"INSAT","White",2000000.0,"Geostationary",true,"ISRO",2500.0,2020,true,"Communication","India");
		sat1.getSatelliteDetails();

		Satellite sat2 = new Satellite();
		sat2.getSatelliteDetails();
	}
}