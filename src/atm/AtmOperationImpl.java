package atm;

import java.util.ArrayList;
import java.util.List;

public class AtmOperationImpl implements AtmInterface {

    private final Atm atm = new Atm();
    private final List<String> miniStatement = new ArrayList<>();

    @Override
    public void viewBalance() {
        System.out.println("Available Balance: Rs. " + atm.getBalance());
    }

    @Override
    public void withdrawAmount(double amount) {

        if (amount % 500 != 0) {
            System.out.println("Please enter the amount in multiples of 500.");
            return;
        }

        try {
            atm.withdraw(amount);

            System.out.println("Please collect your cash: Rs. " + amount);
            miniStatement.add("Withdrawn: Rs. " + amount);

            viewBalance();

        } catch (InvalidAmountException | InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void depositAmount(double amount) {

        try {
            atm.deposit(amount);

            System.out.println("Amount deposited: Rs. " + amount);
            miniStatement.add("Deposited: Rs. " + amount);

            viewBalance();

        } catch (InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void viewMiniStatement() {

        if (miniStatement.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        System.out.println("----- MINI STATEMENT -----");

        for (int i = 0; i < miniStatement.size(); i++) {
            System.out.println((i + 1) + ". " + miniStatement.get(i));
        }
    }
}