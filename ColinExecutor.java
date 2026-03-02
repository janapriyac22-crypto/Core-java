class ColinExecutor {

    public static void main(String[] args) {

        Colin colin = new Colin();

        colin.productName = "Colin Glass Cleaner";
        colin.usage = "Glass Cleaning";
        colin.quantityInMl = 500;
        colin.price = 120;

        System.out.println("Product name is: " + colin.productName);
        System.out.println("Usage is: " + colin.usage);
        System.out.println("Quantity (ml): " + colin.quantityInMl);
        System.out.println("Price is: " + colin.price);
    }
}