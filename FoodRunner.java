class FoodRunner {

    public static void main(String[] args) {

        Pizza pizza = new Pizza();

        pizza.type = "Veg";

        System.out.println("Food type is: " + pizza.type);

        
        String type = pizza.getType();
        System.out.println("Type from method: " + type);
    }
}