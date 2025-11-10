
package com.mycompany.productsales;

/**
 *ProductSales class
 *Implements IProductSales interface
 * Calculates total, average,max and min sales
 * displays a product sales report using 2D arrays
 */
public class Productsales implements IProductSales{

  //===Interface Implementations===
    @Override
    public int TotalSales(int[][] productSales){
        int total = 0;
        for (int[] year : productSales){
           for (int sale : year){
        
              total += sale;
           }
        }
         return max;
    }
   
    @Override
    public int MaxSale(int[][] productSales){
     int max = productSales[0][0];
     for (int[] year : productSales) {
        for (int sale : year){
         if (sale > max){
             max = sale;
         }
        }
       }
      return max;
    }
   
    @Override
    public int MinSale(int[][] productSales){
       int min = productSales[0][0];
       for (int[] year : productSales){
          for (int sale : year){
            if (sale < min){
               min = sale;
            }
          }
       }
       return min;
    }
    
    //===Etra helper method===
    
    public double AverageSales(int[][] productSales){
      int total = TotalSales(productSales);
      int count = 0;
      for (int[] year : productSales){
          count += year.length;
      }
      return(double) total / count;
    }
    
    //===Main method ===
    public static void main(String[] args){
     //Sales data: 2years *3 quarters
     int[][] salesData ={
         {300, 150, 700},  //Year 1
         {250, 200, 600} //Year 2
     };
     
    ProductSales ps = new ProductSales();
    
    int total = ps.TotalSales(salesData);
    double average = ps.AverageSales(salesData);
    int max = ps.MaxSale(salesData);
    int min = ps.MinSale(salesData);
    
    
    System.out.println("=== PRODUCT SALES REPORT ===");
    System.out.println("Total Sales: " + total);
    System.out.println("Average Sales: " + average);
    System.out.println("Maximum Sale: " + max);
    System.out.println("Minimum Sale: " + min);
    
    
    
    }
}
