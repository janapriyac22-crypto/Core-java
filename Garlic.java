class Garlic{

	int id;
	String type;
	String color;
	String taste;
	double price;
	String origin;
	String brand;
	double weight;
	String quality;
	String form;
	boolean organic;
	boolean fresh;
	String packaging;
	String company;
	String country;
	int harvestYear;
	String usage;
	String grade;
	String aroma;
	String storage;

	public Garlic(int id,String type,String color,String taste,double price,String origin,String brand,double weight,String quality,String form,boolean organic,boolean fresh,String packaging,String company,String country,int harvestYear,String usage,String grade,String aroma,String storage){

		this.id=id;
		this.type=type;
		this.color=color;
		this.taste=taste;
		this.price=price;
		this.origin=origin;
		this.brand=brand;
		this.weight=weight;
		this.quality=quality;
		this.form=form;
		this.organic=organic;
		this.fresh=fresh;
		this.packaging=packaging;
		this.company=company;
		this.country=country;
		this.harvestYear=harvestYear;
		this.usage=usage;
		this.grade=grade;
		this.aroma=aroma;
		this.storage=storage;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.type);
		System.out.println(this.color);
		System.out.println(this.taste);
		System.out.println(this.price);
		System.out.println(this.origin);
		System.out.println(this.brand);
		System.out.println(this.weight);
		System.out.println(this.quality);
		System.out.println(this.form);
		System.out.println(this.organic);
		System.out.println(this.fresh);
		System.out.println(this.packaging);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.harvestYear);
		System.out.println(this.usage);
		System.out.println(this.grade);
		System.out.println(this.aroma);
		System.out.println(this.storage);
	}
}