class SoapExecutor {

    public static void main(String[] args) {

        String brand = Soap.getBrand();
        System.out.println("The name of the brand is : " + brand);

        String itemWeight = Soap.getItemWeight();
        System.out.println("The item weight is : " + itemWeight);

        double itemDimensions = Soap.getItemDimensions();
        System.out.println("The item dimensions are : " + itemDimensions);

        String scent = Soap.getScent();
        System.out.println("The scent is : " + scent);

        String ageRange = Soap.getAgeRange();
        System.out.println("The age range is : " + ageRange);

        String skinType = Soap.getSkinType();
        System.out.println("The skin type is : " + skinType);

        long upc = Soap.getUpc();
        System.out.println("The UPC is : " + upc);

        String originCountry = Soap.getOriginCountry();
        System.out.println("The origin country is : " + originCountry);

        long price = Soap.getPrice();
        System.out.println("The price is : " + price);

        int discountPercentage = Soap.getDiscountPercentage();
        System.out.println("The discount percentage is : " + discountPercentage);
    }
}
