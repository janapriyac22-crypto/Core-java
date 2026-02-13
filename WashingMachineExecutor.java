class WashingMachineExecutor {

    public static void main(String[] args) {

        String productName = WashingMachine.getProductName();
        System.out.println("The product name is : " + productName);

        String brand = WashingMachine.getBrand();
        System.out.println("The brand is : " + brand);

        String color = WashingMachine.getColor();
        System.out.println("The color is : " + color);

        String design = WashingMachine.getDesign();
        System.out.println("The design is : " + design);

        String capacity = WashingMachine.getCapacity();
        System.out.println("The capacity is : " + capacity);

        String washType = WashingMachine.getWashType();
        System.out.println("The wash type is : " + washType);

        double price = WashingMachine.getPrice();
        System.out.println("The price is : " + price);

        int programs = WashingMachine.getPrograms();
        System.out.println("The number of programs is : " + programs);

        String motorType = WashingMachine.getMotorType();
        System.out.println("The motor type is : " + motorType);

        String warranty = WashingMachine.getWarranty();
        System.out.println("The warranty is : " + warranty);
    }
}
