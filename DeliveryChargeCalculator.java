package com.mycompany.labsheet05;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class DeliveryChargeCalculator {

    // Returns the base charge
    public double calculateCharge(double baseCharge) {
        return baseCharge;
    }

    // Returns the base charge plus a distance charge (100.0 per km)
    public double calculateCharge(double baseCharge, double distanceKm) {
        return baseCharge + (distanceKm * 100.0);
    }

    // Returns the base charge plus distance and weight charges (50.0 per kg)
    public double calculateCharge(double baseCharge, double distanceKm, double weightKg) {
        return baseCharge + (distanceKm * 100.0) + (weightKg * 50.0);
    }

    // Adds an extra charge only if express delivery is selected (500.0 extra)
    public double calculateCharge(double baseCharge, boolean expressDelivery) {
        double charge = baseCharge;
        if (expressDelivery) {
            charge += 500.0;
        }
        return charge;
    }
}
