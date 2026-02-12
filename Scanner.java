class Scanner{

    static boolean isTurnedOn;

    static boolean onOrOff() {

        if (isTurnedOn == false) {
            isTurnedOn = true;
            System.out.println("the Scanner is turned on");
        } else if (isTurnedOn == true) {
            isTurnedOn = false;
            System.out.println("the Scanner is turned off");
        }

        return isTurnedOn;
    }
}