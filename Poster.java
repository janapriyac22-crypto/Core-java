class Poster{
	int posterId;
	String brand;
	String colour;
	double price;
	int height;
	int width;
	String material;
	String theme;
	boolean laminated;
	String country;
	double weight;
	boolean waterproof;

	public Poster(){
	}

	public Poster(int posterId,String brand,String colour,double price,int height,int width,String material,String theme,boolean laminated,String country,double weight,boolean waterproof){
		this.posterId = posterId;
		this.brand = brand;
		this.colour = colour;
		this.price = price;
		this.height = height;
		this.width = width;
		this.material = material;
		this.theme = theme;
		this.laminated = laminated;
		this.country = country;
		this.weight = weight;
		this.waterproof = waterproof;
	}

	public void getPosterDetails(){
		System.out.println(this.posterId);
		System.out.println(this.brand);
		System.out.println(this.colour);
		System.out.println(this.price);
		System.out.println(this.height);
		System.out.println(this.width);
		System.out.println(this.material);
		System.out.println(this.theme);
		System.out.println(this.laminated);
		System.out.println(this.country);
		System.out.println(this.weight);
		System.out.println(this.waterproof);
	}
}