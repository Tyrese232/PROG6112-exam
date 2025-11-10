/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.report;

/**
 *
 * @author lab_services_student
 */
public class SalesReporter {

    public static void main(String[] args) {
        // 1. Store the product sales data using a 2D array:
        int[][] salesData = {
            {300, 150, 700}, // Year 1 sales
            {250, 200, 600}  // Year 2 sales
        };

        // Initialize variables for calculations
        int totalSales = 0;
        int maxSale = Integer.MIN_VALUE;
        int minSale = Integer.MAX_VALUE;
        int numberOfQuarters = 0;

        // 2. Iterate through the array to perform calculations
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                totalSales += sale;
                numberOfQuarters++;

                if (sale > maxSale) {
                    maxSale = sale;
                }

                if (sale < minSale) {
                    minSale = sale;
                }
            }
        }

        // Calculate the precise average
        double preciseAverageSales = (double) totalSales / numberOfQuarters;
        
        // **NEW STEP:** Round the precise average to the nearest whole number.
        // Math.round() returns a long, so we cast it to an int.
        int roundedAverageSales = (int) Math.round(preciseAverageSales);

        // 3. Print the sales report
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("---------------------------");
        System.out.println("Total sales:  " + totalSales);
        // Print the rounded integer value
        System.out.println("Average sales: " + roundedAverageSales); 
        System.out.println("Maximum sale: " + maxSale);
        System.out.println("Minimum sale: " + minSale);
        System.out.println("---------------------------");
    }
}