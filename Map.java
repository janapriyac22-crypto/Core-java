class Map{

	int id;
	String type;
	String region;
	String color;
	double price;
	String brand;
	String material;
	double weight;
	String scale;
	String usage;
	boolean laminated;
	boolean waterproof;
	String company;
	String country;
	int publishYear;
	String language;
	String size;
	String theme;
	String quality;
	String packaging;

	public Map(int id,String type,String region,String color,double price,String brand,String material,double weight,String scale,String usage,boolean laminated,boolean waterproof,String company,String country,int publishYear,String language,String size,String theme,String quality,String packaging){

		this.id=id;
		this.type=type;
		this.region=region;
		this.color=color;
		this.price=price;
		this.brand=brand;
		this.material=material;
		this.weight=weight;
		this.scale=scale;
		this.usage=usage;
		this.laminated=laminated;
		this.waterproof=waterproof;
		this.company=company;
		this.country=country;
		this.publishYear=publishYear;
		this.language=language;
		this.size=size;
		this.theme=theme;
		this.quality=quality;
		this.packaging=packaging;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.type);
		System.out.println(this.region);
		System.out.println(this.color);
		System.out.println(this.price);
		System.out.println(this.brand);
		System.out.println(this.material);
		System.out.println(this.weight);
		System.out.println(this.scale);
		System.out.println(this.usage);
		System.out.println(this.laminated);
		System.out.println(this.waterproof);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.publishYear);
		System.out.println(this.language);
		System.out.println(this.size);
		System.out.println(this.theme);
		System.out.println(this.quality);
		System.out.println(this.packaging);
	}
}