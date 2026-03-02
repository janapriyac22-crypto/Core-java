class MilitaryHotelExecutor{

	public static void main(String[] args){
	
		MilitaryHotel hotel = new MilitaryHotel();
		
		hotel.hotelname = "Rajanna Military Hotel";
		hotel.address = "Rajajinagar";
		hotel.owner = "Rajanna";
		hotel.star = 4;
		
		System.out.println("the hotel name is:" + hotel.hotelname);
		System.out.println("the address of the hotel is:" + hotel.address );
		System.out.println("Owner of the hotel:" + hotel.owner);
		System.out.println("Star rating for the hotel:" + hotel.star);
	}
}