class Paper{

	int id;
	String brand;
	String color;
	String size;
	String type;
	double price;
	int quantity;
	String quality;
	double weight;
	String texture;
	boolean recycled;
	boolean waterproof;
	String usage;
	String company;
	String country;
	int manufacturingYear;
	String packaging;
	String grade;
	String finish;
	String storage;

	public Paper(int id,String brand,String color,String size,String type,double price,int quantity,String quality,double weight,String texture,boolean recycled,boolean waterproof,String usage,String company,String country,int manufacturingYear,String packaging,String grade,String finish,String storage){

		this.id=id;
		this.brand=brand;
		this.color=color;
		this.size=size;
		this.type=type;
		this.price=price;
		this.quantity=quantity;
		this.quality=quality;
		this.weight=weight;
		this.texture=texture;
		this.recycled=recycled;
		this.waterproof=waterproof;
		this.usage=usage;
		this.company=company;
		this.country=country;
		this.manufacturingYear=manufacturingYear;
		this.packaging=packaging;
		this.grade=grade;
		this.finish=finish;
		this.storage=storage;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.brand);
		System.out.println(this.color);
		System.out.println(this.size);
		System.out.println(this.type);
		System.out.println(this.price);
		System.out.println(this.quantity);
		System.out.println(this.quality);
		System.out.println(this.weight);
		System.out.println(this.texture);
		System.out.println(this.recycled);
		System.out.println(this.waterproof);
		System.out.println(this.usage);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.manufacturingYear);
		System.out.println(this.packaging);
		System.out.println(this.grade);
		System.out.println(this.finish);
		System.out.println(this.storage);
	}
}