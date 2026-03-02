class DoloExecutor {

    public static void main(String[] args) {

        Dolo dolo = new Dolo();

        dolo.medicineName = "Dolo 650";
        dolo.purpose = "Fever and Pain Relief";
        dolo.tabletsCount = 15;
        dolo.price = 35;

        System.out.println("Medicine name is: " + dolo.medicineName);
        System.out.println("Purpose is: " + dolo.purpose);
        System.out.println("Tablets count: " + dolo.tabletsCount);
        System.out.println("Price is: " + dolo.price);
    }
}