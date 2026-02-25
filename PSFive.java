class PSFive {

    static String brand;
    static String model;
    static double price;
    static int storage;
    static String color;
    static boolean isDiscVersion;
    static boolean is4KSupported;
    static int controllerCount;
    static String processor;
    static double weight;

    public boolean createPSFive(String brandName, String modelName, double psPrice,
                                int psStorage, String psColor, boolean disc,
                                boolean is4K, int controllers, String cpu, double psWeight) {

        boolean isPSCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isStorageValid = false;
        boolean isColorValid = false;
        boolean isDiscValid = false;
        boolean is4KValid = false;
        boolean isControllerValid = false;
        boolean isProcessorValid = false;
        boolean isWeightValid = false;

        if (brandName != null && !brandName.isEmpty()) {
            brand = brandName;
            isBrandValid = true;
            System.out.println("Brand is valid");
        } else {
            System.out.println("Brand is invalid");
        }

        if (modelName != null && !modelName.isEmpty()) {
            model = modelName;
            isModelValid = true;
            System.out.println("Model is valid");
        } else {
            System.out.println("Model is invalid");
        }

        if (psPrice > 0) {
            price = psPrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (psStorage > 0) {
            storage = psStorage;
            isStorageValid = true;
            System.out.println("Storage is valid");
        } else {
            System.out.println("Storage is invalid");
        }

        if (psColor != null && !psColor.isEmpty()) {
            color = psColor;
            isColorValid = true;
            System.out.println("Color is valid");
        } else {
            System.out.println("Color is invalid");
        }

        isDiscVersion = disc;
        isDiscValid = true;

        is4KSupported = is4K;
        is4KValid = true;

        if (controllers > 0) {
            controllerCount = controllers;
            isControllerValid = true;
            System.out.println("Controller count is valid");
        } else {
            System.out.println("Controller count is invalid");
        }

        if (cpu != null && !cpu.isEmpty()) {
            processor = cpu;
            isProcessorValid = true;
            System.out.println("Processor is valid");
        } else {
            System.out.println("Processor is invalid");
        }

        if (psWeight > 0) {
            weight = psWeight;
            isWeightValid = true;
            System.out.println("Weight is valid");
        } else {
            System.out.println("Weight is invalid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isStorageValid &&
            isColorValid && isDiscValid && is4KValid &&
            isControllerValid && isProcessorValid && isWeightValid) {

            isPSCreated = true;
        }

        return isPSCreated;
    }

    public static void getPSFiveDetails() {

        System.out.println("PS5 Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Storage: " + storage);
        System.out.println("Color: " + color);
        System.out.println("Disc Version: " + isDiscVersion);
        System.out.println("4K Supported: " + is4KSupported);
        System.out.println("Controller Count: " + controllerCount);
        System.out.println("Processor: " + processor);
        System.out.println("Weight: " + weight);
    }
}

