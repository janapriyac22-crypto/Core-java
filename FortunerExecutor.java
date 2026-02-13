class FortunerExecutor {

    public static void main(String[] args) {

        String carColor = Fortuner.getCarColor();
        System.out.println("The color of car is: " + carColor);

        String fuelType = Fortuner.getFuelType();
        System.out.println("The type of fuel is: " + fuelType);

        String transmission = Fortuner.getTransmission();
        System.out.println("The car transmission is: " + transmission);

        String engineSize = Fortuner.getEngineSize();
        System.out.println("The size of engine is: " + engineSize);

        String milage = Fortuner.getMilage();
        System.out.println("The mileage of car is: " + milage);

        String warranty = Fortuner.getWarranty();
        System.out.println("The warranty of car is: " + warranty);

        String seatingCapacity = Fortuner.getSeatingCapacity();
        System.out.println("The seating capacity of car is: " + seatingCapacity);

        String fuelTankCapacity = Fortuner.getFuelTankCapacity();
        System.out.println("The capacity of fuel tank is: " + fuelTankCapacity);

        String bodyType = Fortuner.getBodyType();
        System.out.println("The body type of car is: " + bodyType);

        long carPrice = Fortuner.getCarPrice();
        System.out.println("The car price is: " + carPrice);
    }
}
