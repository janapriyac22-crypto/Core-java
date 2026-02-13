class LipStickExecutor {

    public static void main(String[] args) {

        String brand = LipStick.getBrand();
        System.out.println("The name of the brand is: " + brand);

        String itemWeight = LipStick.getItemWeight();
        System.out.println("The item weight is: " + itemWeight);

        String colour = LipStick.getColour();
        System.out.println("The item colour is: " + colour);

        String scent = LipStick.getScent();
        System.out.println("The scent is: " + scent);

        String ageRange = LipStick.getAgeRange();
        System.out.println("The age range is: " + ageRange);

        String skinType = LipStick.getSkinType();
        System.out.println("The skin type is: " + skinType);

        int shades = LipStick.getShades();
        System.out.println("The number of shades is: " + shades);

        String originCountry = LipStick.getOriginCountry();
        System.out.println("The origin country is: " + originCountry);

        long price = LipStick.getPrice();
        System.out.println("The price is: " + price);

        int discount = LipStick.getDiscountPercentage();
        System.out.println("The discount percentage is: " + discount);
    }
}
