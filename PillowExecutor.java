class PillowExecutor {

    public static void main(String[] args) {

        Pillow pillow = new Pillow();

        pillow.brandName = "SleepWell";
        pillow.material = "Memory Foam";
        pillow.size = "Medium";
        pillow.price = 1200;

        System.out.println("Brand name is: " + pillow.brandName);
        System.out.println("Material is: " + pillow.material);
        System.out.println("Size is: " + pillow.size);
        System.out.println("Price is: " + pillow.price);
    }
}