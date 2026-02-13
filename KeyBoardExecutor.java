class KeyBoardExecutor {

    public static void main(String[] args) {

        String productName = KeyBoard.getProductName();
        System.out.println("The product name is: " + productName);

        String brand = KeyBoard.getBrand();
        System.out.println("The brand is: " + brand);

        String color = KeyBoard.getColor();
        System.out.println("The color is: " + color);

        String design = KeyBoard.getDesign();
        System.out.println("The design is: " + design);

        String connectivity = KeyBoard.getConnectivity();
        System.out.println("The connectivity is: " + connectivity);

        String layout = KeyBoard.getLayout();
        System.out.println("The keyboard layout is: " + layout);

        double price = KeyBoard.getPrice();
        System.out.println("The price is: " + price);

        String compatibility = KeyBoard.getCompatibility();
        System.out.println("The compatibility is: " + compatibility);

        String batteryType = KeyBoard.getBatteryType();
        System.out.println("The battery type is: " + batteryType);

        String warranty = KeyBoard.getWarranty();
        System.out.println("The warranty is: " + warranty);
    }
}
