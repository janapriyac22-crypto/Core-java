class Bucket {

    String brand;
    String color;
    int capacity;
    int price;
    boolean hasHandle;

    Bucket(){
    }

    Bucket(String brand, String color, int capacity, int price, boolean hasHandle){
        this.brand = brand;
        this.color = color;
        this.capacity = capacity;
        this.price = price;
        this.hasHandle = hasHandle;
    }
}