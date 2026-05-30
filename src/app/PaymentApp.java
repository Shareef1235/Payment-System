package app;

import java.util.Scanner;
import Payment.*;

public class PaymentApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("******* Payment System *****");
        System.out.println("1. UPI");
        System.out.println("2. CARD");
        System.out.println("3. NET BANKING");
        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        Pay pay = null;

        switch (choice) {
            case 1:
                pay = new UpiPayment();
                break;

            case 2:
                pay = new CardPayment();
                break;

            case 3:
                pay = new NetPayment();
                break;

            default:
                System.out.println("Invalid Choice");
                sc.close();
                return;
        }

        pay.pay(amount);

        sc.close();
    }
}