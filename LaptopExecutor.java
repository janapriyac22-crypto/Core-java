class LaptopExecutor{
	public static void main(String[] args){

		Laptop laptop1 = new Laptop(1,"Dell","Silver",75000.0,16,"Intel i7",true,"Dell",1.8,512,true,"USA");
		laptop1.getLaptopDetails();

		Laptop laptop2 = new Laptop();
		laptop2.getLaptopDetails();

	}
}