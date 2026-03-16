class PVR{

	int id;
	String name;
	String location;
	String city;
	String state;
	int screens;
	double ticketPrice;
	String movieType;
	String soundSystem;
	boolean ac;
	boolean onlineBooking;
	String company;
	String country;
	int openedYear;
	String seatingType;
	String foodCourt;
	String parking;
	String screenType;
	String languageSupport;
	String rating;

	public PVR(int id,String name,String location,String city,String state,int screens,double ticketPrice,String movieType,String soundSystem,boolean ac,boolean onlineBooking,String company,String country,int openedYear,String seatingType,String foodCourt,String parking,String screenType,String languageSupport,String rating){

		this.id=id;
		this.name=name;
		this.location=location;
		this.city=city;
		this.state=state;
		this.screens=screens;
		this.ticketPrice=ticketPrice;
		this.movieType=movieType;
		this.soundSystem=soundSystem;
		this.ac=ac;
		this.onlineBooking=onlineBooking;
		this.company=company;
		this.country=country;
		this.openedYear=openedYear;
		this.seatingType=seatingType;
		this.foodCourt=foodCourt;
		this.parking=parking;
		this.screenType=screenType;
		this.languageSupport=languageSupport;
		this.rating=rating;
	}

	public void display(){
		System.out.println(this.id);
		System.out.println(this.name);
		System.out.println(this.location);
		System.out.println(this.city);
		System.out.println(this.state);
		System.out.println(this.screens);
		System.out.println(this.ticketPrice);
		System.out.println(this.movieType);
		System.out.println(this.soundSystem);
		System.out.println(this.ac);
		System.out.println(this.onlineBooking);
		System.out.println(this.company);
		System.out.println(this.country);
		System.out.println(this.openedYear);
		System.out.println(this.seatingType);
		System.out.println(this.foodCourt);
		System.out.println(this.parking);
		System.out.println(this.screenType);
		System.out.println(this.languageSupport);
		System.out.println(this.rating);
	}
}