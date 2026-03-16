class Toxic{

	int id;
	String name;
	String type;
	String color;
	String effect;
	double level;
	String source;
	String usage;
	String chemicalName;
	boolean dangerous;
	boolean flammable;
	String storage;
	String company;
	String country;
	int manufactureYear;
	String container;
	String safetyLevel;
	String smell;
	String category;
	String notes;

	public Toxic(int id,String name,String type,String color,String effect,double level,String source,String usage,String chemicalName,boolean dangerous,boolean flammable,String storage,String company,String country,int manufactureYear,String container,String safetyLevel,String smell,String category,String notes){

		this.id=id;
		this.name=name;
		this.type=type;
		this.color=color;
		this.effect=effect;
		this.level=level;
		this.source=source;
		this.usage=usage;
		this.chemicalName=chemicalName;
		this.dangerous=dangerous;
		this.flammable=flammable;
		this.storage=storage;
		this.company=company;
		this.country=country;
		this.manufactureYear=manufactureYear;
		this.container=container;
		this.safetyLevel=safetyLevel;
		this.smell=smell;
		this.category=category;
		this.notes=notes;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.type);
		System.out.println(this.color);
		System.out.println(this.effect);
		System.out.println(this.level);
		System.out.println(this.source);
		System.out.println(this.usage);
		System.out.println(this.chemicalName);
		System.out.println(this.dangerous);
		System.out.println(this.flammable);
		System.out.println(this.storage);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.manufactureYear);
		System.out.println(this.container);
		System.out.println(this.safetyLevel);
		System.out.println(this.smell);
		System.out.println(this.category);
		System.out.println(this.notes);
	}
}