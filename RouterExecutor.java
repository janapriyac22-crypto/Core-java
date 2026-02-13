class RouterExecutor {

    public static void main(String[] args) {

        String productName = Router.getProductName();
        System.out.println("The product name is : " + productName);

        String brand = Router.getBrand();
        System.out.println("The brand is : " + brand);

        String color = Router.getColor();
        System.out.println("The color is : " + color);

        String design = Router.getDesign();
        System.out.println("The design is : " + design);

        String speed = Router.getSpeed();
        System.out.println("The speed is : " + speed);

        String frequency = Router.getFrequency();
        System.out.println("The frequency is : " + frequency);

        double price = Router.getPrice();
        System.out.println("The price is : " + price);

        String antennas = Router.getAntennas();
        System.out.println("The antennas are : " + antennas);

        String security = Router.getSecurity();
        System.out.println("The security type is : " + security);

        String warranty = Router.getWarranty();
        System.out.println("The warranty is : " + warranty);
    }
}
