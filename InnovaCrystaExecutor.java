class InnovaCrystaExecutor {

    public static void main(String[] args) {

        String carColor = InnovaCrysta.getCarColor();
        System.out.println("The color of car is : " + carColor);

        String fuelType = InnovaCrysta.getFuelType();
        System.out.println("The type of fuel is : " + fuelType);

        String transmission = InnovaCrysta.getTransmission();
        System.out.println("The car transmission is : " + transmission);

        String engineSize = InnovaCrysta.getEngineSize();
        System.out.println("The size of engine is : " + engineSize);

        String milage = InnovaCrysta.getMilage();
        System.out.println("The milage of car is : " + milage);

        String maxPower = InnovaCrysta.getMaxPower();
        System.out.println("The max power of car is : " + maxPower);

        String seatingCapacity = InnovaCrysta.getSeatingCapacity();
        System.out.println("The seating capacity of car is : " + seatingCapacity);

        String fuelTankCapacity = InnovaCrysta.getFuelTankCapacity();
        System.out.println("The capacity of fuel tank is : " + fuelTankCapacity);

        String carSize = InnovaCrysta.getCarSize();
        System.out.println("The size of car is : " + carSize);

        long carPrice = InnovaCrysta.getCarPrice();
        System.out.println("The car price is : " + carPrice);
    }
}
