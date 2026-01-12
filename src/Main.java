import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add");
            System.out.println("2. List");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            } else if (choice == 1) {
                System.out.println("Add option selected.");
            } else if (choice == 2) {
                System.out.println("List option selected.");
            } else {
                System.out.println("Invalid option.");
            }
        }
    }
}
