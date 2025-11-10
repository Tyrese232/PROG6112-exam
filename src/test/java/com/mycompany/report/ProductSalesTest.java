/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.report;

// Place this file in a 'test' package (e.g., src/test/java/your_package/)

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Ensure this path matches the location of your IProductSales and ProductSales files
// import your_package.IProductSales; 
// import your_package.ProductSales; 

public class ProductSalesTest {

    private ProductSales salesCalculator;
    private int[] testSalesData;

    @BeforeEach
    void setUp() {
        // Instantiate the class to be tested
        salesCalculator = new ProductSales(); 
        
        // Combined sales data from Q.1.1: {300, 150, 700, 250, 200, 600}
        testSalesData = new int[] {300, 150, 700, 250, 200, 600};
    }

    /**
     * Test Name: CalculateTotalSales_ReturnsTotalSales
     * Test Purpose: Determine the correct total sales value (2200) is returned.
     */
    @Test
    void CalculateTotalSales_ReturnsTotalSales() {
        // Arrange
        int expectedTotal = 2200; 
        
        // Act
        int actualTotal = salesCalculator.TotalSales(testSalesData);
        
        // Assert
        assertEquals(expectedTotal, actualTotal, 
                     "TotalSales should return the sum of all sales (2200).");
    }

    /**
     * Test Name: AverageSales_ReturnsAverageProductSales
     * Test Purpose: Determine the correct average sales value is returned.
     */
    @Test
    void AverageSales_ReturnsAverageProductSales() {
        // Arrange
        // Precise Average: 2200 / 6 = 366.6666666666667
        double expectedAverage = (double) 2200 / 6; 
        
        // Delta is required for double comparison to account for tiny floating-point errors.
        double delta = 0.00001; 
        
        // Act
        double actualAverage = salesCalculator.AverageSales(testSalesData);
        
        // Assert
        // Uses the three-argument assertEquals for double comparison
        assertEquals(expectedAverage, actualAverage, delta, 
                     "AverageSales should return the precise average (approx 366.6667).");
    }
    
    // --- Bonus Tests for MaxSale and MinSale (Recommended for full coverage) ---

    @Test
    void MaxSale_ReturnsMaximumValue() {
        int expectedMax = 700;
        int actualMax = salesCalculator.MaxSale(testSalesData);
        assertEquals(expectedMax, actualMax, "MaxSale should return the highest value (700).");
    }

    @Test
    void MinSale_ReturnsMinimumValue() {
        int expectedMin = 150;
        int actualMin = salesCalculator.MinSale(testSalesData);
        assertEquals(expectedMin, actualMin, "MinSale should return the lowest value (150).");
    }
}