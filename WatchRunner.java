class WatchRunner {

    public static void main(String[] args) {

        SmartWatch watch = new SmartWatch();

        watch.brand = "Apple";

        System.out.println("Watch brand is: " + watch.brand);

        
        String brand = watch.getBrand();
        System.out.println("Brand from method: " + brand);
    }
}