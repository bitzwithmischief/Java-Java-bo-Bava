/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package edu.forsythtech.cskinner.multiples;

/**
 *
 * @author C. Favian Skinner
 * @date 1-16-2026
 */
import java.util.Scanner;
        
public class Multiples { // Beginning of Class 'Multiples'

    public static void main(String[] args) { // Begin 'main' method
        
        // Create new instance of Scanner Class capture user input.
        Scanner inputObject = new Scanner(System.in); // Create object from Scanner class called 'inputObject'
        
        // Call 'finder' method to execute programs logic below
        finder(inputObject);
        
    } //END Method main
    
    public static void finder(Scanner inputObject) { // START Method finder
        System.out.println("Please enter WHOLE numbers, no floating point integers!");
        
        System.out.print("Please enter your first number: "); // FIRST PROMPT
        int numberOne = inputObject.nextInt(); // First user integer input  
        System.out.print("Please enter your second number: "); // SECOND PROMPT
        int numberTwo = inputObject.nextInt(); // Second user integer input
        
        if (numberTwo == 0) { // Input validation, preventing division by zero.
            System.out.println("Undefined, cannot divide by ZERO!"); // If 0 used, prompt user.
            } // Close if statement
        
           else { // Control flow to check the divisibility of given integers
                int moduloResult = numberOne % numberTwo; // Use the modulo operator to find if two numbers are divisible by each other
                if (moduloResult == 0) { // Divisible numbers will return a remainder of ZERO
                    System.out.println("SUCCESS: Given integers are DIVISIBLE");
                } else {
                    System.out.println("ERROR: Result not equal to 1, given integers are NOT DIVISIBLE!"); // Divisions with remainders 
                    }
            } // Close else conditional statement 
        } // End method main      
    } // End of Method finder