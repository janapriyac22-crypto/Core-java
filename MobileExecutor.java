class MobileExecutor {

    public static void main(String[] args) {

        String brand = Mobile.getBrand();
        System.out.println("The name of the mobile brand is: " + brand);

        String os = Mobile.getOperatingSystem();
        System.out.println("The operating system is: " + os);

        String cpuModel = Mobile.getCpuModel();
        System.out.println("The CPU model is: " + cpuModel);

        String ram = Mobile.getRamMemorySize();
        System.out.println("The RAM memory size is: " + ram);

        String cpuSpeed = Mobile.getCpuSpeed();
        System.out.println("The CPU speed is: " + cpuSpeed);

        String storage = Mobile.getMemoryStorage();
        System.out.println("The memory storage is: " + storage);

        String color = Mobile.getMobileColor();
        System.out.println("The mobile color is: " + color);

        String camera = Mobile.getMonsterCamera();
        System.out.println("The monster camera is: " + camera);

        long price = Mobile.getMobilePrice();
        System.out.println("The mobile price is: " + price);

        float emi = Mobile.getEmi();
        System.out.println("The EMI is: " + emi);
    }
}
