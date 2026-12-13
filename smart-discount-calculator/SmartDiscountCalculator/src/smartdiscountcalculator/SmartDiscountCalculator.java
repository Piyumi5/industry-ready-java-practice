/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package smartdiscountcalculator;

import java.util.Scanner;
/**
 *
 * @author Nadeeshani
 */
public class SmartDiscountCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Customer type (REGULAR/STUDENT/PREMIUM): ");
        String type = sc.nextLine().trim().toUpperCase();

        if (!isValidType(type)) {
            System.out.println("Error: invalid customer type.");
            return;
        }

        System.out.print("Purchase amount (LKR): ");
        if (!sc.hasNextDouble()) {
            System.out.println("Error: amount must be a number.");
            return;
        }
        double amount = sc.nextDouble();
        sc.nextLine();

        if (amount <= 0) {
            System.out.println("Error: amount must be greater than zero.");
            return;
        }

        System.out.print("Member? (Yes/No): ");
        String memberInput = sc.nextLine().trim().toUpperCase();
        if (!memberInput.equals("YES") && !memberInput.equals("NO")) {
            System.out.println("Error: membership must be Yes or No.");
            return;
        }
        boolean isMember = memberInput.equals("YES");

        int percent = calculateDiscountPercent(type, amount, isMember);
        double discount = amount * percent / 100.0;
        double finalAmount = amount - discount;

        System.out.println("\n===== BILL SUMMARY =====");
        System.out.println("Customer type : " + type);
        System.out.println("Member        : " + (isMember ? "Yes" : "No"));
        System.out.printf("Purchase      : LKR %,.2f%n", amount);
        System.out.println("Discount      : " + percent + "%");
        System.out.printf("Discount amt  : LKR %,.2f%n", discount);
        System.out.printf("Final amount  : LKR %,.2f%n", finalAmount);
        System.out.println("========================");
    }

    static boolean isValidType(String type) {
        return type.equals("REGULAR") || type.equals("STUDENT") || type.equals("PREMIUM");
    }

    static int calculateDiscountPercent(String type, double amount, boolean isMember) {
        int percent = 0;

        if (type.equals("STUDENT")) {
            percent = 5;
        } else if (type.equals("PREMIUM")) {
            percent = 10;
        }

        if (amount >= 10000) {
            percent = percent + 5;
        }

        if (isMember) {
            percent = percent + 2;
        }

        if (percent > 20) {
            percent = 20;
        }

        return percent;
    }
}
    
