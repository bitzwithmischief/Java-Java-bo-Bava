/**
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package edu.forsythtech.cskinner.travelbudget;
/**
 *
 * @author C. Favian Skinner
 * @date 1-16-2026, finished 1-18
 * @date UPDATED 1-18-2026 - fixed replaced all float assignments to double to mimic currency
 */
//Importing of Scanner class from Java API
import java.util.Scanner;

// Begin class TravelBudget
public class TravelBudget {

    // main method for program execution
    public static void main(String[] args) {
        Scanner user_input = new Scanner(System.in); // Construct new Scanner object for use.
        BudgetCalclator(user_input); // THIS IS WHAT TRIPPED ME UP! Not sure why I needed this exactly, stumbled upon the fix at the end?! Literally the last statement typed.
    }

    // Creation of BudegetCalculator method - carries out program logic
    public static void BudgetCalclator(Scanner user_input) {
        System.out.println("Enter total day's needed for boarding: "); //Prompt for total days needed in hotel.
        int daysNeeded = user_input.nextInt(); // Declare variable to accept users input for total days needed at hotel
        System.out.println("Enter daily rate of selected hotel room: ");
        double hotelDailyRate = user_input.nextDouble(); // Declare variable to accept users input for cost of hotel per-day
        double totalHotelPrice = daysNeeded * hotelDailyRate; // Declare varible, calculates total price of hotel stay
        System.out.printf("Total price for %d days is: $%.2f%n", daysNeeded, totalHotelPrice); // Display total price and days needed.


        //Total miles to hotel
        System.out.println("Enter total miles to destination hotel (floats accepted): ");// Prompt user, miles to hotel
        double milesTraveled = user_input.nextDouble(); //Declare variable 'milesTraveled'
        System.out.printf("Confirming miles to be traveled: %.2f", milesTraveled); //Confirmation message

        //Reimbursment per-mile
        double perMileRate = 00.52; // Declare variable for amount reimbursed per-mile.
        double mileageCost = perMileRate * milesTraveled; // Declare variable for travel's reimbursment total
        System.out.printf("Travel reimbursed at 0.52 per-mile. Your total: %.2f%n", mileageCost); // Prompt showing user total of travel reimbursement

        //Calculating Trip Total Cost
        double totalTripCost = totalHotelPrice + mileageCost; // Declare variable 'totalTripCost'
        System.out.printf("Final Cost of Trip: %.2f", totalTripCost); // Prompt showing user sum of all costs.

    } // End method BudgetCalculator
} // End of method main