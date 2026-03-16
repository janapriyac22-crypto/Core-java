class DumbBell{

	int id;
	String brand;
	String material;
	String color;
	double price;
	double weight;
	String shape;
	String type;
	boolean rubberCoated;
	boolean adjustable;
	String company;
	String country;
	int manufactureYear;
	String size;
	String quality;
	String finish;
	String gripType;
	String usage;
	String packaging;
	String warranty;

	public DumbBell(int id,String brand,String material,String color,double price,double weight,String shape,String type,boolean rubberCoated,boolean adjustable,String company,String country,int manufactureYear,String size,String quality,String finish,String gripType,String usage,String packaging,String warranty){

		this.id=id;
		this.brand=brand;
		this.material=material;
		this.color=color;
		this.price=price;
		this.weight=weight;
		this.shape=shape;
		this.type=type;
		this.rubberCoated=rubberCoated;
		this.adjustable=adjustable;
		this.company=company;
		this.country=country;
		this.manufactureYear=manufactureYear;
		this.size=size;
		this.quality=quality;
		this.finish=finish;
		this.gripType=gripType;
		this.usage=usage;
		this.packaging=packaging;
		this.warranty=warranty;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.brand);
		System.out.println(this.material);
		System.out.println(this.color);
		System.out.println(this.price);
		System.out.println(this.weight);
		System.out.println(this.shape);
		System.out.println(this.type);
		System.out.println(this.rubberCoated);
		System.out.println(this.adjustable);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.manufactureYear);
		System.out.println(this.size);
		System.out.println(this.quality);
		System.out.println(this.finish);
		System.out.println(this.gripType);
		System.out.println(this.usage);
		System.out.println(this.packaging);
		System.out.println(this.warranty);
	}
}