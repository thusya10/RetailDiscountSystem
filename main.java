/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.thusya.retail.app;


import lk.thusya.retail.factory.DiscountFactory;
import lk.thusya.retail.factory.DiscountStrategy;
import lk.thusya.retail.observer.Customer;
import lk.thusya.retail.observer.PromotionService;
import lk.thusya.retail.singleton.DatabaseConnection;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DatabaseConnection db = DatabaseConnection.getInstance();
        db.log("Application started.");

        PromotionService promotionService = new PromotionService();
        Customer c1 = new Customer("Thusya");
        Customer c2 = new Customer("Customer");
        promotionService.registerObserver(c1);
        promotionService.registerObserver(c2);

        while (true) {

            System.out.println("\n===== Retail Discount System =====");
            System.out.println("1. Calculate Discount");
            System.out.println("2. Publish Promotion");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String option = sc.nextLine();

            if (option.equals("1")) {

                System.out.print("Enter Customer Type (REGULAR / PREMIUM / GOLD): ");
                String type = sc.nextLine();

                System.out.print("Enter Bill Amount: ");
                double amount = Double.parseDouble(sc.nextLine());

                DiscountStrategy strategy = DiscountFactory.createDiscountStrategy(type);
                double discount = strategy.calculateDiscount(amount);
                double finalAmount = amount - discount;

                db.log("Discount calculated for " + strategy.getCustomerType());

                System.out.println("\nCustomer Type : " + strategy.getCustomerType());
                System.out.println("Bill Amount   : " + amount);
                System.out.println("Discount      : " + discount);
                System.out.println("Final Amount  : " + finalAmount);

            } else if (option.equals("2")) {

                System.out.print("Enter Promotion Message: ");
                String promo = sc.nextLine();

                db.log("Promotion published");
                promotionService.publishPromotion("New Offer: " + promo);

            } else if (option.equals("3")) {
                System.out.println("Exit.");
                break;
            }
        }

        sc.close();
    }
}

