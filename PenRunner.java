class PenRunner {

    public static void main(String[] args) {

        GelPen pen = new GelPen();

        pen.color = "Blue";

        System.out.println("Pen color is: " + pen.color);

        
        String color = pen.getColor();
        System.out.println("Color from method: " + color);
    }
}