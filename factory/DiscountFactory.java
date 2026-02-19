/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.thusya.retail.factory;



public class DiscountFactory {

    public static DiscountStrategy createDiscountStrategy(String type) {

        if (type.equalsIgnoreCase("REGULAR")) {
            return new RegularCustomerDiscount();
        } else if (type.equalsIgnoreCase("PREMIUM")) {
            return new PremiumCustomerDiscount();
        } else if (type.equalsIgnoreCase("GOLD")) {
            return new GoldCustomerDiscount();
        } else {
            throw new IllegalArgumentException("Invalid Customer Type");
        }
    }
}

