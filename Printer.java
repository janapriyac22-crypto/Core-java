class Printer {

    static boolean isPrinterOn;

    static boolean onOrOff() {

        if (isPrinterOn == false) {
            isPrinterOn = true;
            System.out.println("the Printer is  on");
        } else if (isPrinterOn == true) {
            isPrinterOn = false;
            System.out.println("the Printer is off");
        }

        return isPrinterOn;
    }
}