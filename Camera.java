class Camera {

    static String brand;
    static String model;
    static double price;
    static int megapixel;
    static String color;
    static boolean isWifiSupported;
    static boolean is4KSupported;
    static int batteryCapacity;
    static String lensType;
    static double weight;

    public boolean createCamera(String brandName, String modelName, double cameraPrice,
                                int mp, String cameraColor, boolean wifi,
                                boolean is4K, int battery, String lens, double cameraWeight) {

        boolean isCameraCreated = false;

        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isMpValid = false;
        boolean isColorValid = false;
        boolean isWifiValid = false;
        boolean is4KValid = false;
        boolean isBatteryValid = false;
        boolean isLensValid = false;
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

        if (cameraPrice > 0) {
            price = cameraPrice;
            isPriceValid = true;
            System.out.println("Price is valid");
        } else {
            System.out.println("Price is invalid");
        }

        if (mp > 0) {
            megapixel = mp;
            isMpValid = true;
            System.out.println("Megapixel is valid");
        } else {
            System.out.println("Megapixel is invalid");
        }

        if (cameraColor != null && !cameraColor.isEmpty()) {
            color = cameraColor;
            isColorValid = true;
            System.out.println("Color is valid");
        } else {
            System.out.println("Color is invalid");
        }

        isWifiSupported = wifi;
        isWifiValid = true;

        is4KSupported = is4K;
        is4KValid = true;

        if (battery > 0) {
            batteryCapacity = battery;
            isBatteryValid = true;
            System.out.println("Battery is valid");
        } else {
            System.out.println("Battery is invalid");
        }

        if (lens != null && !lens.isEmpty()) {
            lensType = lens;
            isLensValid = true;
            System.out.println("Lens is valid");
        } else {
            System.out.println("Lens is invalid");
        }

        if (cameraWeight > 0) {
            weight = cameraWeight;
            isWeightValid = true;
            System.out.println("Weight is valid");
        } else {
            System.out.println("Weight is invalid");
        }

        if (isBrandValid && isModelValid && isPriceValid && isMpValid &&
            isColorValid && isWifiValid && is4KValid &&
            isBatteryValid && isLensValid && isWeightValid) {

            isCameraCreated = true;
        }

        return isCameraCreated;
    }

    public static void getCameraDetails() {

        System.out.println("Camera Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Megapixel: " + megapixel);
        System.out.println("Color: " + color);
        System.out.println("Wifi Supported: " + isWifiSupported);
        System.out.println("4K Supported: " + is4KSupported);
        System.out.println("Battery Capacity: " + batteryCapacity);
        System.out.println("Lens Type: " + lensType);
        System.out.println("Weight: " + weight);
    }
}