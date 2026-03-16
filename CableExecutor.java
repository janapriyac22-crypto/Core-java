class CableExecutor{
	public static void main(String[] args){

		Cable cable1 = new Cable(1,"Sony","Black",250.0,"USB",2,"TypeC",true,"Sony",1.2,true,"China");
		cable1.getCableDetails();

		Cable cable2 = new Cable();
		cable2.getCableDetails();

	}
}