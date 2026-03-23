class ChairRunner {

    public static void main(String[] args) {

        OfficeChair chair = new OfficeChair();

        chair.type = "Revolving";

        System.out.println("Chair type is: " + chair.type);

        
        String type = chair.getType();
        System.out.println("Type from method: " + type);
    }
}