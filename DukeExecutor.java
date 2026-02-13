class DukeExecutor {

    public static void main(String[] args) {

        String bikeName = Duke.getBikeName();
        System.out.println("The bike name is: " + bikeName);

        String bikeColor = Duke.getBikeColor();
        System.out.println("The bike color is: " + bikeColor);

        String milage = Duke.getMilage();
        System.out.println("The bike mileage is: " + milage);

        String fuelType = Duke.getFuelType();
        System.out.println("The fuel type is: " + fuelType);

        String fuelTankCapacity = Duke.getFuelTankCapacity();
        System.out.println("The fuel tank capacity is: " + fuelTankCapacity);

        String tyreType = Duke.getTyreType();
        System.out.println("The tyre type is: " + tyreType);

        String displacement = Duke.getDisplacement();
        System.out.println("The displacement is: " + displacement);

        String topSpeed = Duke.getTopSpeed();
        System.out.println("The top speed is: " + topSpeed);

        String instrumentCluster = Duke.getInstrumentCluster();
        System.out.println("The instrument cluster is: " + instrumentCluster);

        long bikePrice = Duke.getBikePrice();
        System.out.println("The bike price is: " + bikePrice);
    }
}
