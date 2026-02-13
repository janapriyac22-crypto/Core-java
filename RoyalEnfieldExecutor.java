class RoyalEnfieldExecutor {

    public static void main(String[] args) {

        String bikeName = RoyalEnfield.getBikeName();
        System.out.println("The bike name is : " + bikeName);

        String bikeColor = RoyalEnfield.getBikeColor();
        System.out.println("The bike color is : " + bikeColor);

        String milage = RoyalEnfield.getMilage();
        System.out.println("The bike milage is : " + milage);

        String fuelType = RoyalEnfield.getFuelType();
        System.out.println("The fuel type is : " + fuelType);

        String fuelTankCapacity = RoyalEnfield.getFuelTankCapacity();
        System.out.println("The capacity of fuel tank is : " + fuelTankCapacity);

        String tyreType = RoyalEnfield.getTyreType();
        System.out.println("The type of tyre is : " + tyreType);

        String displacement = RoyalEnfield.getDisplacement();
        System.out.println("The displacement is : " + displacement);

        String emissionStandard = RoyalEnfield.getEmissionStandard();
        System.out.println("The emission standard is : " + emissionStandard);

        String battery = RoyalEnfield.getBattery();
        System.out.println("The battery capacity is : " + battery);

        long bikePrice = RoyalEnfield.getBikePrice();
        System.out.println("The price of bike is : " + bikePrice);
    }
}
