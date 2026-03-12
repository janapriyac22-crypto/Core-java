class GunExecutor{
	public static void main(String[] args){
	
	Gun gun = new Gun(124, "A K 47", "short", "Wide","Trigger",true,100);
	
	System.out.println("the gun id javac GunExecutoris:" + gun.gunId);
	System.out.println("the gun name is:" + gun.gunName);
	System.out.println("the gun type is:" + gun.type);
	System.out.println("the gun fire mode is:" + gun.firingMode);     // we need to use instance variables
	
	
	String ref = new String();
	System.out.println(ref);
	}
}