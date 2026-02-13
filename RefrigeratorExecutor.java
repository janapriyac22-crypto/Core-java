class RefrigeratorExecutor {

    public static void main(String[] args) {

        String productName = Refrigerator.getProductName();
        System.out.println("The product name is : " + productName);

        String brand = Refrigerator.getBrand();
        System.out.println("The brand is : " + brand);

        String color = Refrigerator.getColor();
        System.out.println("The color is : " + color);

        String design = Refrigerator.getDesign();
        System.out.println("The design is : " + design);

        String capacity = Refrigerator.getCapacity();
        System.out.println("The capacity is : " + capacity);

        String coolingType = Refrigerator.getCoolingType();
        System.out.println("The cooling type is : " + coolingType);

        double price = Refrigerator.getPrice();
        System.out.println("The price is : " + price);

        int shelves = Refrigerator.getShelves();
        System.out.println("The number of shelves is : " + shelves);

        String energyRating = Refrigerator.getEnergyRating();
        System.out.println("The energy rating is : " + energyRating);

        String warranty = Refrigerator.getWarranty();
        System.out.println("The warranty is : " + warranty);
    }
}
