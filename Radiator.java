class Radiator{

    static boolean isRadiatorOn;

    static boolean onOrOff() {

        if (isRadiatorOn == false) {
            isRadiatorOn = true;
            System.out.println("the Radiator is  on");
        } else if (isRadiatorOn == true) {
            isRadiatorOn = false;
            System.out.println("the Radiator is off");
        }

        return isRadiatorOn;
    }
}