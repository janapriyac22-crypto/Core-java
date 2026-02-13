class KawasakiExecutor {

    public static void main(String[] args) {

        String bikeName = Kawasaki.getBikeName();
        System.out.println("The bike name is : " + bikeName);

        String bikeColor = Kawasaki.getBikeColor();
        System.out.println("The bike color is : " + bikeColor);

        String milage = Kawasaki.getMilage();
        System.out.println("The bike milage is : " + milage);

        String fuelType = Kawasaki.getFuelType();
        System.out.println("The fuel type is : " + fuelType);

        String fuelTankCapacity = Kawasaki.getFuelTankCapacity();
        System.out.println("The capacity of fuel tank is : " + fuelTankCapacity);

        String tyreType = Kawasaki.getTyreType();
        System.out.println("The type of tyre is : " + tyreType);

        String displacement = Kawasaki.getDisplacement();
        System.out.println("The displacement is : " + displacement);

        String maxPower = Kawasaki.getMaxPower();
        System.out.println("The max power is : " + maxPower);

        String maxTorque = Kawasaki.getMaxTorque();
        System.out.println("The max torque is : " + maxTorque);

        long bikePrice = Kawasaki.getBikePrice();
        System.out.println("The price of bike is : " + bikePrice);
    }
}
