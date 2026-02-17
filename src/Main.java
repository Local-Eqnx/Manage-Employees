import java.util.*;

public class Main {
    static void main(String[] args) {
        display();
    }

    static void display() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("------------------");
            System.out.println("Welcome to Business Inc.!");
            System.out.println(" ");
            System.out.println("Are you an employee of this establishment?\n(Yes or No)");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("Yes")) {
                System.out.println("Welcome!\nYou are a hardworking unit.");
                System.out.println(" ");
                System.out.println("Are you a regular employee or a contract employee?\n(Regular or Contract)");
                String choice2 = sc.nextLine();

                if (choice2.equalsIgnoreCase("Regular")) {
                    database.regularEmployee RE = new database.regularEmployee("1001", "John", 19000);
                    System.out.println("Hello, " + RE.name);
                    RE.receipt1();
                } else if (choice2.equalsIgnoreCase("Contract")) {
                    database.contractEmployee CE = new database.contractEmployee("1002", "Erwin", 149);
                    System.out.println("Hello, " + CE.name);
                    CE.receipt2();
                } else {
                    System.out.println("Invalid Choice.");
                }
            } else if (choice.equalsIgnoreCase("No")) {
                System.out.println("Goodbye and good luck on your endeavors\nMay luck be ever in your favor");
                break;
            } else {
                System.out.println("tarung dira chuy\nSeryuso raba ko");
            }
        }
    }
}