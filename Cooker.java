class Cooker {

    static boolean isCooking;

    static boolean onOrOff() {

        if (isCooking == true) {
            isCooking = false;
            System.out.println("the cooker is turned off..");
        } else if (isCooking == false) {
            isCooking = true;
            System.out.println("the cooker is turned on..");
        }

        return isCooking;
    }
}
