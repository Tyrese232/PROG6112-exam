/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.report;

/**
 *
 * @author lab_services_student
 */
// IProductSales.java
public interface IProductSales {
    
    // public abstract is implied for interface methods
    int TotalSales(int[] productSales);
    
    double AverageSales(int[] productSales);
    
    int MaxSale(int[] productSales);
    
    int MinSale(int[] productSales);
}