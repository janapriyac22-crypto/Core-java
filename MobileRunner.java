class MobileRunner {

    public static void main(String[] args) {

        SmartMobile sm = new SmartMobile();

        sm.model = "Samsung Galaxy";

        System.out.println("Mobile model is: " + sm.model);

        
        String model = sm.getModel();
        System.out.println("Model from method: " + model);
    }
}