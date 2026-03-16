class Trophy{

	int id;
	String name;
	String material;
	String color;
	double price;
	String shape;
	double weight;
	String size;
	String event;
	String brand;
	boolean engraved;
	boolean shiny;
	String company;
	String country;
	int manufactureYear;
	String design;
	String quality;
	String finish;
	String packaging;
	String warranty;

	public Trophy(int id,String name,String material,String color,double price,String shape,double weight,String size,String event,String brand,boolean engraved,boolean shiny,String company,String country,int manufactureYear,String design,String quality,String finish,String packaging,String warranty){

		this.id=id;
		this.name=name;
		this.material=material;
		this.color=color;
		this.price=price;
		this.shape=shape;
		this.weight=weight;
		this.size=size;
		this.event=event;
		this.brand=brand;
		this.engraved=engraved;
		this.shiny=shiny;
		this.company=company;
		this.country=country;
		this.manufactureYear=manufactureYear;
		this.design=design;
		this.quality=quality;
		this.finish=finish;
		this.packaging=packaging;
		this.warranty=warranty;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.material);
		System.out.println(this.color);
		System.out.println(this.price);
		System.out.println(this.shape);
		System.out.println(this.weight);
		System.out.println(this.size);
		System.out.println(this.event);
		System.out.println(this.brand);
		System.out.println(this.engraved);
		System.out.println(this.shiny);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.manufactureYear);
		System.out.println(this.design);
		System.out.println(this.quality);
		System.out.println(this.finish);
		System.out.println(this.packaging);
		System.out.println(this.warranty);
	}
}