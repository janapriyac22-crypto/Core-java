class BreezaExecutor {

    public static void main(String[] args) {

        String carColor = Breeza.getCarColor();
        System.out.println("The color of car is : " + carColor);

        String fuelType = Breeza.getFuelType();
        System.out.println("The type of fuel is : " + fuelType);

        String transmission = Breeza.getTransmission();
        System.out.println("The car transmission is : " + transmission);

        String engineSize = Breeza.getEngineSize();
        System.out.println("The size of engine is : " + engineSize);

        String milage = Breeza.getMilage();
        System.out.println("The milage of car is : " + milage);

        String warranty = Breeza.getWarranty();
        System.out.println("The warranty of car is : " + warranty);

        String seatingCapacity = Breeza.getSeatingCapacity();
        System.out.println("The seating capacity of car is : " + seatingCapacity);

        String fuelTankCapacity = Breeza.getFuelTankCapacity();
        System.out.println("The capacity of fuel tank is : " + fuelTankCapacity);

        String carSize = Breeza.getCarSize();
        System.out.println("The size of car is : " + carSize);

        long carPrice = Breeza.getCarPrice();
        System.out.println("The car price is : " + carPrice);
    }
}
