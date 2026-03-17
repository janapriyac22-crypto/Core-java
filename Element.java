class Element {

	int atomicNumber;
	String elementName;
	String symbol;
	double atomicMass;

	public Element(int atomicNumber, String elementName, String symbol, double atomicMass){
		this.atomicNumber = atomicNumber;
		this.elementName = elementName;
		this.symbol = symbol;
		this.atomicMass = atomicMass;
	}

	public void displayDetails(){
		System.out.println("Atomic Number: " + atomicNumber);
		System.out.println("Element Name: " + elementName);
		System.out.println("Symbol: " + symbol);
		System.out.println("Atomic Mass: " + atomicMass);
	}
}