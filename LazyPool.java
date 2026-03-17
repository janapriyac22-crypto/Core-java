class LazyPool {

	int poolId;
	String poolName;
	double depth;
	int capacity;

	public LazyPool(int poolId, String poolName, double depth, int capacity){
		this.poolId = poolId;
		this.poolName = poolName;
		this.depth = depth;
		this.capacity = capacity;
	}

	public void displayDetails(){
		System.out.println("Pool Id: " + poolId);
		System.out.println("Pool Name: " + poolName);
		System.out.println("Depth: " + depth);
		System.out.println("Capacity: " + capacity);
	}
}