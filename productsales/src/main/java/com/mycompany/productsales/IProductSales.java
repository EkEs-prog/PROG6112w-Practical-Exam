
package com.mycompany.productsales;

/**
 *
 * Interface defining product-sales operations.
 */
public interface IProductSales {
    int TotalSales(int[][] productSales);
    int MaxSale(int[][] productSales);
    int MinSale(int[][] productSales);
}
