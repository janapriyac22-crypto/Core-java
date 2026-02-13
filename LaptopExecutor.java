class LaptopExecutor {

    public static void main(String[] args) {

        String productName = Laptop.getProductName();
        System.out.println("The product name is: " + productName);

        String brand = Laptop.getBrand();
        System.out.println("The brand is: " + brand);

        String color = Laptop.getColor();
        System.out.println("The color is: " + color);

        String design = Laptop.getDesign();
        System.out.println("The design is: " + design);

        String storage = Laptop.getStorage();
        System.out.println("The storage is: " + storage);

        int ram = Laptop.getRam();
        System.out.println("The RAM is: " + ram + " GB");

        double price = Laptop.getPrice();
        System.out.println("The price is: " + price);

        String processor = Laptop.getProcessor();
        System.out.println("The processor is: " + processor);

        String os = Laptop.getOs();
        System.out.println("The operating system is: " + os);

        String warranty = Laptop.getWarranty();
        System.out.println("The warranty is: " + warranty);
    }
}
