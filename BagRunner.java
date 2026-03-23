class BagRunner {

    public static void main(String[] args) {

        SchoolBag bag = new SchoolBag();

        bag.color = "Black";

        System.out.println("Bag color is: " + bag.color);

        
        String color = bag.getColor();
        System.out.println("Color from method: " + color);
    }
}