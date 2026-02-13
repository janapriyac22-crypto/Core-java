class MobilePhoneExecutor {

    public static void main(String[] args) {

        String productName = MobilePhone.getProductName();
        System.out.println("The product name is : " + productName);

        String brand = MobilePhone.getBrand();
        System.out.println("The brand is : " + brand);

        String color = MobilePhone.getColor();
        System.out.println("The color is : " + color);

        String design = MobilePhone.getDesign();
        System.out.println("The design is : " + design);

        String storage = MobilePhone.getStorage();
        System.out.println("The storage is : " + storage);

        int ram = MobilePhone.getRam();
        System.out.println("The RAM is : " + ram + " GB");

        double price = MobilePhone.getPrice();
        System.out.println("The price is : " + price);

        String processor = MobilePhone.getProcessor();
        System.out.println("The processor is : " + processor);

        String battery = MobilePhone.getBattery();
        System.out.println("The battery is : " + battery);

        String warranty = MobilePhone.getWarranty();
        System.out.println("The warranty is : " + warranty);
    }
}
