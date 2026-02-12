class EarPhones {

    static boolean isTurnedOn;

    static boolean onOrOff() {

        if (isTurnedOn == false) {
            isTurnedOn = true;
            System.out.println("the EarPhone is switched on");
        } else if (isTurnedOn == true) {
            isTurnedOn = false;
            System.out.println("the EarPhone is switched off");
        }

        return isTurnedOn;
    }
}