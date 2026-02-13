class HeadPhoneExecutor {

    public static void main(String[] args) {

        String productName = HeadPhone.getProductName();
        System.out.println("The product name is: " + productName);

        String brand = HeadPhone.getBrand();
        System.out.println("The brand is: " + brand);

        String color = HeadPhone.getColor();
        System.out.println("The color is: " + color);

        String design = HeadPhone.getDesign();
        System.out.println("The design is: " + design);

        String connectivity = HeadPhone.getConnectivity();
        System.out.println("The connectivity is: " + connectivity);

        int batteryLife = HeadPhone.getBatteryLife();
        System.out.println("The battery life is: " + batteryLife + " hours");

        double price = HeadPhone.getPrice();
        System.out.println("The price is: " + price);

        String soundType = HeadPhone.getSoundType();
        System.out.println("The sound type is: " + soundType);

        String mic = HeadPhone.getMic();
        System.out.println("The microphone availability is: " + mic);

        String warranty = HeadPhone.getWarranty();
        System.out.println("The warranty is: " + warranty);
    }
}
