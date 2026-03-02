class AgarbattiExecutor {

    public static void main(String[] args) {

        Agarbatti agarbatti = new Agarbatti();

        agarbatti.brandName = "Cycle Pure";
        agarbatti.fragrance = "Jasmine";
        agarbatti.sticksCount = 100;
        agarbatti.price = 65;

        System.out.println("Brand name is: " + agarbatti.brandName);
        System.out.println("Fragrance is: " + agarbatti.fragrance);
        System.out.println("Sticks count: " + agarbatti.sticksCount);
        System.out.println("Price is: " + agarbatti.price);
    }
}