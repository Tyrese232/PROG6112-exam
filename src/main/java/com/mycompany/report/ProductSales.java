/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.report;

/**
 *
 * @author lab_services_student
 */
// ProductSales.java
public class ProductSales implements IProductSales {

    @Override
    public int TotalSales(int[] productSales) {
        int total = 0;
        for (int sale : productSales) {
            total += sale;
        }
        return total;
    }

    @Override
    public double AverageSales(int[] productSales) {
        if (productSales.length == 0) {
            return 0.0;
        }
        // Reuse TotalSales method
        int total = TotalSales(productSales);
        // Cast to double for floating-point division
        return (double) total / productSales.length; 
    }

    @Override
    public int MaxSale(int[] productSales) {
        if (productSales.length == 0) {
            return 0; // Or throw an exception for empty array
        }
        int max = Integer.MIN_VALUE;
        for (int sale : productSales) {
            if (sale > max) {
                max = sale;
            }
        }
        return max;
    }

    @Override
    public int MinSale(int[] productSales) {
        if (productSales.length == 0) {
            return 0; // Or throw an exception for empty array
        }
        int min = Integer.MAX_VALUE;
        for (int sale : productSales) {
            if (sale < min) {
                min = sale;
            }
        }
        return min;
    }
}
