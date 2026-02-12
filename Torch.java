class Torch{

    static boolean isTurnedOn;

    static boolean onOrOff() {

        if (isTurnedOn == false) {
            isTurnedOn = true;
            System.out.println("the Torch is turned on");
        } else if (isTurnedOn == true) {
            isTurnedOn = false;
            System.out.println("the Torch is turned off");
        }

        return isTurnedOn;
    }
}