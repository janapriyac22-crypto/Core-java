class BarExecutor {

    public static void main(String[] args) {

        Bar bar = new Bar();

        bar.barName = "Royal Spirits Bar";
        bar.location = "MG Road";
        bar.owner = "Suresh";
        bar.rating = 5;
		bar.openTime = "9 am";
		bar.closeTime = "12 am";
		bar.isOpen = true;

        System.out.println("The bar name is: " + bar.barName);
        System.out.println("The location of the bar is: " + bar.location);
        System.out.println("Owner of the bar: " + bar.owner);
        System.out.println("Rating of the bar: " + bar.rating);
		System.out.println("opening time of the bar: " + bar.openTime);
		System.out.println("Closing time of the bar: " + bar.closeTime);
		System.out.println("Is bar open: " + bar.isOpen );
    }
}