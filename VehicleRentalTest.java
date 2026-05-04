/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsheet05;

public class VehicleRentalTest {
    public static void main(String[] args) {
        // Storing both objects using Vehicle references
        Vehicle vehicle1 = new Car("C-1234", "Toyota", 3, 5000.0);
        Vehicle vehicle2 = new Bike("B-9876", "Yamaha", 5, 200.0);

        System.out.println("--- Car Info ---");
        vehicle1.displayVehicleInfo();
        System.out.println("Total Cost: " + vehicle1.calculateRentalCost());

        System.out.println("\n--- Bike Info ---");
        vehicle2.displayVehicleInfo();
        System.out.println("Total Cost: " + vehicle2.calculateRentalCost());
    }
}
