class FaceWashExecutor {

    public static void main(String[] args) {

        String brand = FaceWash.getBrand();
        System.out.println("The brand is: " + brand);

        String itemWeight = FaceWash.getItemWeight();
        System.out.println("The item weight is: " + itemWeight);

        double itemDimensions = FaceWash.getItemDimensions();
        System.out.println("The item dimensions are: " + itemDimensions);

        String scent = FaceWash.getScent();
        System.out.println("The scent is: " + scent);

        String ageRange = FaceWash.getAgeRange();
        System.out.println("The age range is: " + ageRange);

        String skinType = FaceWash.getSkinType();
        System.out.println("The skin type is: " + skinType);

        String modelName = FaceWash.getModelName();
        System.out.println("The model name is: " + modelName);

        String originCountry = FaceWash.getOriginCountry();
        System.out.println("The origin country is: " + originCountry);

        long price = FaceWash.getPrice();
        System.out.println("The price is: " + price);

        int discount = FaceWash.getDiscountPercentage();
        System.out.println("The discount percentage is: " + discount);
    }
}
