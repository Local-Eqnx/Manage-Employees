public class database {
    static String employeeID;
    static String name;

    database(String employeeID, String name) {
        this.employeeID = employeeID;
        this.name = name;

    }

    static class regularEmployee extends database {
        protected int totalSalary;
        protected int basicSalary;

        regularEmployee(String employeeID, String name, int basicSalary) {
            super(employeeID, name);
            this.basicSalary = basicSalary;
        }

        public int calculation1() {
            int bonus = 1000;
            totalSalary = basicSalary + bonus;
            return totalSalary;
        }

        public void receipt1() {
            System.out.println("-----------------------");
            System.out.println("Employee ID: " + employeeID);
            System.out.println("Name: " + name);
            System.out.println("Type: Regular");
            System.out.println("Basic Salary: "+ basicSalary);
            System.out.println("Bonus: " + 1000);
            System.out.println("Total Salary: " + calculation1());
            System.out.println("-----------------------");
        }
    }

    static class contractEmployee extends database {
        protected int totalSalary;
        protected int hourlyRate;

        public contractEmployee(String employeeID, String name, int hourlyRate) {
            super(employeeID, name);
            this.hourlyRate = hourlyRate;
        }

        public int calculation2() {
            int workHours = 48;
            totalSalary = workHours * hourlyRate;
            return totalSalary;
        }

        public void receipt2() {
            System.out.println("-----------------------");
            System.out.println("Employee ID: " + employeeID);
            System.out.println("Name: " + name);
            System.out.println("Type: Contract");
            System.out.println("Hourly Rate: Php 149/hrs");
            System.out.println("Work hours(per Week): " + 48);
            System.out.println("Total Salary: " + calculation2());        }
    }

}
