/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsheet05;

public class DeliveryChargeTest {
    public static void main(String[] args) {
        DeliveryChargeCalculator calculator = new DeliveryChargeCalculator();

        System.out.println("Base Charge: " + calculator.calculateCharge(200.0));
        System.out.println("Base + Distance Charge: " + calculator.calculateCharge(200.0, 5.0));
        System.out.println("Base + Distance + Weight Charge: " + calculator.calculateCharge(200.0, 5.0, 10.0));
        System.out.println("Base + Express Delivery: " + calculator.calculateCharge(200.0, true));
    }
}