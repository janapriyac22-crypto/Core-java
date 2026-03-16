class Shampoo{

	int id;
	String brand;
	String type;
	String fragrance;
	double price;
	double quantity;
	String hairType;
	boolean herbal;
	boolean chemicalFree;
	String company;
	String country;
	int manufactureYear;
	String color;
	String packaging;
	String quality;
	String usage;
	String expiry;
	String size;
	String ingredients;
	String notes;

	public Shampoo(int id,String brand,String type,String fragrance,double price,double quantity,String hairType,boolean herbal,boolean chemicalFree,String company,String country,int manufactureYear,String color,String packaging,String quality,String usage,String expiry,String size,String ingredients,String notes){

		this.id=id;
		this.brand=brand;
		this.type=type;
		this.fragrance=fragrance;
		this.price=price;
		this.quantity=quantity;
		this.hairType=hairType;
		this.herbal=herbal;
		this.chemicalFree=chemicalFree;
		this.company=company;
		this.country=country;
		this.manufactureYear=manufactureYear;
		this.color=color;
		this.packaging=packaging;
		this.quality=quality;
		this.usage=usage;
		this.expiry=expiry;
		this.size=size;
		this.ingredients=ingredients;
		this.notes=notes;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.brand);
		System.out.println(this.type);
		System.out.println(this.fragrance);
		System.out.println(this.price);
		System.out.println(this.quantity);
		System.out.println(this.hairType);
		System.out.println(this.herbal);
		System.out.println(this.chemicalFree);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.manufactureYear);
		System.out.println(this.color);
		System.out.println(this.packaging);
		System.out.println(this.quality);
		System.out.println(this.usage);
		System.out.println(this.expiry);
		System.out.println(this.size);
		System.out.println(this.ingredients);
		System.out.println(this.notes);
	}
}