package com.mycompany.studentaveragecalculator;


/*
 * This program demostrates good progrmming practices.
 * corrct variable types and scope.
 * clear naming conventions
 * proper use of comments
 * avoids redundant code
 * Efficient design
 * ST10445255
 * PROG6112 Examination
 * General Requirements 
 */




public class StudentAverageCalculator {
        
    public static void main(String[] args){
         int[] marks = {80, 90, 75, 92, 88}; //Example marks for one student
         //Calculate and display the average using a helper method
         double avarage = calculateAverage(marks); 
        System.out.println("Student Avarage: " + avarage);
      
    }   

/*   
 * Calculates the avarage mark from an array of integers.
 * @param marks an array of student marks
 * @return the average value as a double
 */
    public static double calculateAverage(int[] marks) {
          //Check to avoid division by zero
          if (marks == null || marks.length == 0) {
              return 0.0;
          }
    int sum = 0;
    for (int mark : marks){
        sum += mark;
    }
   //Convert sum to double before division for accuracy
   return(double) sum / marks.length;
     }
   
}
