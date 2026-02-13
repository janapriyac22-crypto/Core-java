class AirConditionerExecutor {

    public static void main(String[] args) {

        String productName = AirConditioner.getProductName();
		System.out.println("The product name is: " + productName);
		
        String brand = AirConditioner.getBrand();
		System.out.println("The brand is: " + brand);
		
        String color = AirConditioner.getColor();
		System.out.println("The color is: " + color);
		
        String design = AirConditioner.getDesign();
		System.out.println("The design is: " + design);
		
        String capacity = AirConditioner.getCapacity();
		System.out.println("The capacity is: " + capacity);
		
        String starRating = AirConditioner.getStarRating();
		System.out.println("The star rating is: " + starRating);
		
        double price = AirConditioner.getPrice();
		System.out.println("The price is: " + price);
		
        String compressor = AirConditioner.getCompressor();
		 System.out.println("The compressor is: " + compressor);
		 
        String refrigerant = AirConditioner.getRefrigerant();
		System.out.println("The refrigerant is: " + refrigerant);
		
        String warranty = AirConditioner.getWarranty();
		System.out.println("The warranty is: " + warranty);

        
        
    }
}
