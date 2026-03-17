class PeriodicTable {

	String tableName;
	int totalElements;
	String scientist;
	Element element;

	public PeriodicTable(String tableName, int totalElements, String scientist, Element element){
		this.tableName = tableName;
		this.totalElements = totalElements;
		this.scientist = scientist;
		this.element = element;
	}

	public void displayDetails(){

		System.out.println("Table Name: " + tableName);
		System.out.println("Total Elements: " + totalElements);
		System.out.println("Scientist: " + scientist);

		element.displayDetails();
		System.out.println("----------------------------");
	}
}