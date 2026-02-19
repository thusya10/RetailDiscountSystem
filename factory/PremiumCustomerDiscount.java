/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.thusya.retail.factory;



public class PremiumCustomerDiscount implements DiscountStrategy {

    public double calculateDiscount(double billAmount) {
        return billAmount * 0.10;
    }

    public String getCustomerType() {
        return "PREMIUM";
    }
}

