class WatchExecutor {

    public static void main(String[] args) {

        String brand = Watch.getBrand();
        System.out.println("The brand is : " + brand);

        String bandColor = Watch.getBandColor();
        System.out.println("The band color is : " + bandColor);

        String caseDiameter = Watch.getCaseDiameter();
        System.out.println("The case diameter is : " + caseDiameter);

        String watchType = Watch.getWatchType();
        System.out.println("The watch type is : " + watchType);

        String itemWeight = Watch.getItemWeight();
        System.out.println("The item weight is : " + itemWeight);

        String warranty = Watch.getWarranty();
        System.out.println("The warranty is : " + warranty);

        String countryOrigin = Watch.getCountryOrigin();
        System.out.println("The country origin is : " + countryOrigin);

        long itemDimensions = Watch.getItemDimensions();
        System.out.println("The item dimensions are : " + itemDimensions);

        long price = Watch.getPrice();
        System.out.println("The price is : " + price);

        float emi = Watch.getEmi();
        System.out.println("The EMI is : " + emi);
    }
}
