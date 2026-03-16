class Google{

	int id;
	String name;
	String founder;
	String ceo;
	String country;
	int foundedYear;
	double revenue;
	int employees;
	String headquarters;
	String service;
	String product;
	String color;
	String type;
	String mission;
	String website;
	String email;
	String location;
	String division;
	String platform;
	String language;

	public Google(int id,String name,String founder,String ceo,String country,int foundedYear,double revenue,int employees,String headquarters,String service,String product,String color,String type,String mission,String website,String email,String location,String division,String platform,String language){
		this.id=id;
		this.name=name;
		this.founder=founder;
		this.ceo=ceo;
		this.country=country;
		this.foundedYear=foundedYear;
		this.revenue=revenue;
		this.employees=employees;
		this.headquarters=headquarters;
		this.service=service;
		this.product=product;
		this.color=color;
		this.type=type;
		this.mission=mission;
		this.website=website;
		this.email=email;
		this.location=location;
		this.division=division;
		this.platform=platform;
		this.language=language;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.founder);
		System.out.println(this.ceo);
		System.out.println(this.country);
		System.out.println(this.foundedYear);
		System.out.println(this.revenue);
		System.out.println(this.employees);
		System.out.println(this.headquarters);
		System.out.println(this.service);
		System.out.println(this.product);
		System.out.println(this.color);
		System.out.println(this.type);
		System.out.println(this.mission);
		System.out.println(this.website);
		System.out.println(this.email);
		System.out.println(this.location);
		System.out.println(this.division);
		System.out.println(this.platform);
		System.out.println(this.language);
	}
}