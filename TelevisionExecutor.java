class TelevisionExecutor{
	public static void main(String[] args){

		Television tv1 = new Television(1,"Samsung","Black",45000.0,55,"LED",true,"Samsung",12.5,3,true,"South Korea");
		tv1.getTelevisionDetails();

		Television tv2 = new Television();
		tv2.getTelevisionDetails();

	}
}