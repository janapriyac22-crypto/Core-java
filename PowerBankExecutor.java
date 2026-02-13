class PowerBankExecutor {

    public static void main(String[] args) {

        String productName = PowerBank.getProductName();
        System.out.println("The product name is : " + productName);

        String brand = PowerBank.getBrand();
        System.out.println("The brand is : " + brand);

        String color = PowerBank.getColor();
        System.out.println("The color is : " + color);

        String design = PowerBank.getDesign();
        System.out.println("The design is : " + design);

        String capacity = PowerBank.getCapacity();
        System.out.println("The capacity is : " + capacity);

        String chargingType = PowerBank.getChargingType();
        System.out.println("The charging type is : " + chargingType);

        double price = PowerBank.getPrice();
        System.out.println("The price is : " + price);

        String outputPorts = PowerBank.getOutputPorts();
        System.out.println("The output ports are : " + outputPorts);

        String weight = PowerBank.getWeight();
        System.out.println("The weight is : " + weight);

        String warranty = PowerBank.getWarranty();
        System.out.println("The warranty is : " + warranty);
    }
}
