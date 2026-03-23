class LaptopRunner {

    public static void main(String[] args) {

        GamingLaptop gl = new GamingLaptop();

        gl.brand = "Asus";

        System.out.println("Laptop brand is: " + gl.brand);

        
        String brand = gl.getBrand();
        System.out.println("Brand from method: " + brand);
    }
}