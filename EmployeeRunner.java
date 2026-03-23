class EmployeeRunner {

    public static void main(String[] args) {

        Developer dev = new Developer();

        dev.name = "Arjun";

        System.out.println("Employee name is: " + dev.name);

        
        String name = dev.getName();
        System.out.println("Name from method: " + name);
    }
}