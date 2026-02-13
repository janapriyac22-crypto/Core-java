class EyeshadowPaletteExecutor {

    public static void main(String[] args) {

        String brand = EyeshadowPalette.getBrand();
        System.out.println("The brand is: " + brand);

        String itemWeight = EyeshadowPalette.getItemWeight();
        System.out.println("The item weight is: " + itemWeight);

        String colour = EyeshadowPalette.getColour();
        System.out.println("The colour is: " + colour);

        String scent = EyeshadowPalette.getScent();
        System.out.println("The scent is: " + scent);

        String ageRange = EyeshadowPalette.getAgeRange();
        System.out.println("The age range is: " + ageRange);

        String skinType = EyeshadowPalette.getSkinType();
        System.out.println("The skin type is: " + skinType);

        int shades = EyeshadowPalette.getShades();
        System.out.println("The number of shades is: " + shades);

        String originCountry = EyeshadowPalette.getOriginCountry();
        System.out.println("The origin country is: " + originCountry);

        long price = EyeshadowPalette.getPrice();
        System.out.println("The price is: " + price);

        int discount = EyeshadowPalette.getDiscountPercentage();
        System.out.println("The discount percentage is: " + discount);
    }
}
