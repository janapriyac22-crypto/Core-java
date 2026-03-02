class SanitizerExecutor {

    public static void main(String[] args) {

        Sanitizer sanitizer = new Sanitizer();

        sanitizer.brandName = "Dettol";
        sanitizer.quantityInMl = 500;
        sanitizer.fragrance = "Lemon";
        sanitizer.price = 180;

        System.out.println("Brand name is: " + sanitizer.brandName);
        System.out.println("Quantity (ml): " + sanitizer.quantityInMl);
        System.out.println("Fragrance is: " + sanitizer.fragrance);
        System.out.println("Price is: " + sanitizer.price);
    }
}