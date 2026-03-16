class Stand{

	int id;
	String type;
	String material;
	String color;
	double price;
	String brand;
	double height;
	double weight;
	String shape;
	String usage;
	boolean foldable;
	boolean adjustable;
	String company;
	String country;
	int manufactureYear;
	String design;
	String quality;
	String finish;
	String warranty;
	String packaging;

	public Stand(int id,String type,String material,String color,double price,String brand,double height,double weight,String shape,String usage,boolean foldable,boolean adjustable,String company,String country,int manufactureYear,String design,String quality,String finish,String warranty,String packaging){

		this.id=id;
		this.type=type;
		this.material=material;
		this.color=color;
		this.price=price;
		this.brand=brand;
		this.height=height;
		this.weight=weight;
		this.shape=shape;
		this.usage=usage;
		this.foldable=foldable;
		this.adjustable=adjustable;
		this.company=company;
		this.country=country;
		this.manufactureYear=manufactureYear;
		this.design=design;
		this.quality=quality;
		this.finish=finish;
		this.warranty=warranty;
		this.packaging=packaging;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.type);
		System.out.println(this.material);
		System.out.println(this.color);
		System.out.println(this.price);
		System.out.println(this.brand);
		System.out.println(this.height);
		System.out.println(this.weight);
		System.out.println(this.shape);
		System.out.println(this.usage);
		System.out.println(this.foldable);
		System.out.println(this.adjustable);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.manufactureYear);
		System.out.println(this.design);
		System.out.println(this.quality);
		System.out.println(this.finish);
		System.out.println(this.warranty);
		System.out.println(this.packaging);
	}
}