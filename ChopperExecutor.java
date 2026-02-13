class ChopperExecutor {

    public static void main(String[] args) {

        String productName = Chopper.getProductName();
        System.out.println("The product name is: " + productName);

        String brand = Chopper.getBrand();
        System.out.println("The brand is: " + brand);

        String color = Chopper.getColor();
        System.out.println("The color is: " + color);

        String material = Chopper.getMaterial();
        System.out.println("The material is: " + material);

        String specialFeature = Chopper.getSpecialFeature();
        System.out.println("The special feature is: " + specialFeature);

        String resolution = Chopper.getResolution();
        System.out.println("The resolution is: " + resolution);

        double price = Chopper.getPrice();
        System.out.println("The price is: " + price);

        String capacity = Chopper.getCapacity();
        System.out.println("The capacity is: " + capacity);

        String discountPercentage = Chopper.getDiscountPercentage();
        System.out.println("The discount percentage is: " + discountPercentage);

        String warranty = Chopper.getWarranty();
        System.out.println("The warranty is: " + warranty);
    }
}
