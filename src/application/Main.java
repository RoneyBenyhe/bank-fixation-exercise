package application;
import java.util.Locale;
import java.util.Scanner;

import entities.Bank;

public class Main {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Bank account;

        System.out.print("Enter account number: ");
        int accountNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter account holder: ");
        String holder = sc.nextLine();

        System.out.print("Is there an initial deposit (y/n)? ");
        char answer = sc.next().charAt(0);

        if (answer == 'y'){
            System.out.print("Enter initial deposit value: ");
            int initialDeposit = sc.nextInt();
            account = new Bank(holder, accountNumber, initialDeposit);   
        } else {
            account = new Bank(holder, accountNumber);
        }

        System.out.println("\nAccount Data: ");
        System.out.println(account + "\n");

        System.out.print("Enter a deposit value: ");
        account.deposit(sc.nextDouble());
        System.out.println("Updated account Data: ");
        System.out.println(account + "\n");

        System.out.print("Enter a withdraw value: ");
        account.withdraw(sc.nextDouble());
        System.out.println("Updated account Data: ");
        System.out.println(account + "\n");

        sc.close();
    }
}
