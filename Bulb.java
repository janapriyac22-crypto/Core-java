class Bulb {

    static boolean isSwitchedOn;

    static boolean onOrOff() {

        if (isSwitchedOn == false) {
            isSwitchedOn = true;
            System.out.println("the bulb is switched on");
        } else if (isSwitchedOn == true) {
            isSwitchedOn = false;
            System.out.println("the bulb is switched off");
        }

        return isSwitchedOn;
    }
}
