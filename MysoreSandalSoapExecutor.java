class MysoreSandalSoapExecutor {

    public static void main(String[] args) {

        MysoreSandalSoap soap = new MysoreSandalSoap();

        soap.brandName = "Mysore Sandal Soap";
        soap.fragrance = "Sandalwood";
        soap.weightInGrams = 150;
        soap.price = 55;

        System.out.println("Brand name is: " + soap.brandName);
        System.out.println("Fragrance is: " + soap.fragrance);
        System.out.println("Weight (grams): " + soap.weightInGrams);
        System.out.println("Price is: " + soap.price);
    }
}