class MatExecutor {

    public static void main(String[] args) {

        Mat mat = new Mat();

        mat.type = "Door Mat";
        mat.material = "Rubber";
        mat.color = "Brown";
        mat.price = 450;

        System.out.println("Type of mat is: " + mat.type);
        System.out.println("Material is: " + mat.material);
        System.out.println("Color is: " + mat.color);
        System.out.println("Price is: " + mat.price);
    }
}