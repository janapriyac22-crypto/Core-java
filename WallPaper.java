class WallPaper{

	int id;
	String brand;
	String color;
	String pattern;
	String material;
	double price;
	String size;
	String texture;
	boolean waterproof;
	boolean washable;
	String design;
	String finish;
	String theme;
	String roomType;
	String country;
	String company;
	double weight;
	String quality;
	String style;
	String warranty;

	public WallPaper(int id,String brand,String color,String pattern,String material,double price,String size,String texture,boolean waterproof,boolean washable,String design,String finish,String theme,String roomType,String country,String company,double weight,String quality,String style,String warranty){

		this.id=id;
		this.brand=brand;
		this.color=color;
		this.pattern=pattern;
		this.material=material;
		this.price=price;
		this.size=size;
		this.texture=texture;
		this.waterproof=waterproof;
		this.washable=washable;
		this.design=design;
		this.finish=finish;
		this.theme=theme;
		this.roomType=roomType;
		this.country=country;
		this.company=company;
		this.weight=weight;
		this.quality=quality;
		this.style=style;
		this.warranty=warranty;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.brand);
		System.out.println(this.color);
		System.out.println(this.pattern);
		System.out.println(this.material);
		System.out.println(this.price);
		System.out.println(this.size);
		System.out.println(this.texture);
		System.out.println(this.waterproof);
		System.out.println(this.washable);
		System.out.println(this.design);
		System.out.println(this.finish);
		System.out.println(this.theme);
		System.out.println(this.roomType);
		System.out.println(this.country);
		System.out.println(this.company);
		System.out.println(this.weight);
		System.out.println(this.quality);
		System.out.println(this.style);
		System.out.println(this.warranty);
	}
}