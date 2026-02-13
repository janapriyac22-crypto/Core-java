class CookerExecutor {

    public static void main(String[] args) {

        String productName = Cooker.getProductName();
        System.out.println("The product name is: " + productName);

        String brand = Cooker.getBrand();
        System.out.println("The brand is: " + brand);

        String color = Cooker.getColor();
        System.out.println("The color is: " + color);

        String capacity = Cooker.getCapacity();
        System.out.println("The capacity is: " + capacity);

        long size = Cooker.getSize();
        System.out.println("The size is: " + size);

        String material = Cooker.getMaterial();
        System.out.println("The material is: " + material);

        double price = Cooker.getPrice();
        System.out.println("The price is: " + price);

        int discount = Cooker.getDiscountPercentage();
        System.out.println("The discount percentage is: " + discount);

        String finishType = Cooker.getFinishType();
        System.out.println("The finish type is: " + finishType);

        String warranty = Cooker.getWarranty();
        System.out.println("The warranty is: " + warranty);
    }
}
