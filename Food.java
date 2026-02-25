class Food {

    static String foodName;
    static String foodType;
    static double price;
    static boolean isVeg;
    static int calories;

    public boolean createFood(String name, String type, double foodPrice,
                              boolean veg, int foodCalories) {

        boolean isFoodCreated = false;

        boolean isNameValid = false;
        boolean isTypeValid = false;
        boolean isPriceValid = false;
        boolean isVegValid = false;
        boolean isCaloriesValid = false;

        if (name != null && !name.isEmpty()) {
            foodName = name;
            isNameValid = true;
            System.out.println("Food name is valid");
        } else {
            System.out.println("Food name is invalid");
        }

        if (type != null && !type.isEmpty()) {
            foodType = type;
            isTypeValid = true;
            System.out.println("Food type is valid");
        } else {
            System.out.println("Food type is invalid");
        }

        if (foodPrice > 0) {
            price = foodPrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        isVeg = veg;
        isVegValid = true;

        if (foodCalories > 0) {
            calories = foodCalories;
            isCaloriesValid = true;
            System.out.println("Calories are valid");
        } else {
            System.out.println("Calories are invalid");
        }

        if (isNameValid && isTypeValid && isPriceValid &&
            isVegValid && isCaloriesValid) {

            isFoodCreated = true;
        }

        return isFoodCreated;
    }

    public static void getFood() {

        System.out.println("Food Details:");
        System.out.println("Name: " + foodName);
        System.out.println("Type: " + foodType);
        System.out.println("Price: " + price);
        System.out.println("Is Veg: " + isVeg);
        System.out.println("Calories: " + calories);
    }
}