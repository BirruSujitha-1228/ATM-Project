package atm;

import java.util.Scanner;

public class UserInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AtmOperationImpl impl = new AtmOperationImpl();

        int atmNumber = 123456;
        int atmPin = 123;

        System.out.println("===== WELCOME TO ATM MACHINE =====");

        int enteredNumber = readInt(sc, "Enter ATM Number: ");
        int enteredPin = readInt(sc, "Enter ATM PIN: ");

        if (atmNumber == enteredNumber && atmPin == enteredPin) {

            System.out.println("\nLogin Successful!");

            while (true) {

                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. View Available Balance");
                System.out.println("2. Withdraw Amount");
                System.out.println("3. Deposit Amount");
                System.out.println("4. View Mini Statement");
                System.out.println("5. Exit");

                int choice = readInt(sc, "Enter your choice: ");

                switch (choice) {

                    case 1:
                        impl.viewBalance();
                        break;

                    case 2:
                        double withdrawAmount =
                                readDouble(sc, "Enter amount to withdraw: ");
                        impl.withdrawAmount(withdrawAmount);
                        break;

                    case 3:
                        double depositAmount =
                                readDouble(sc, "Enter amount to deposit: ");
                        impl.depositAmount(depositAmount);
                        break;

                    case 4:
                        impl.viewMiniStatement();
                        break;

                    case 5:
                        System.out.println("Please collect your ATM card.");
                        System.out.println("Thank you for using our ATM!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }

        } else {
            System.out.println("Incorrect ATM Number or PIN.");
        }

        sc.close();
    }

    private static int readInt(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static double readDouble(Scanner sc, String message) {

        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid amount.");
            }
        }
    }
}