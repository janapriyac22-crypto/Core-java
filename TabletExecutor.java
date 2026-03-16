class TabletExecutor{
	public static void main(String[] args){

		Tablet tablet1 = new Tablet(1,"Apple","Silver",60000.0,8,"M1",true,"Apple",0.5,256,true,"USA");
		tablet1.getTabletDetails();

		Tablet tablet2 = new Tablet();
		tablet2.getTabletDetails();

	}
}