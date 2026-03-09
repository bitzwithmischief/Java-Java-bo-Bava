/**
 * @author Corey F. Skinner
 * @date 02/20/2026
 * @description: Program is built utilizing 4 classes to demonstrate inheritence and composition
 * between classes within a package. Main will gather inppt for each section of the reservation
 * and insert the data back into its respective method. 
 */

import java.util.Scanner;


public class TravelAgent {

    public static void main(String[] args) {
        
        // Scanner object for user input
        var input = new Scanner(System.in);

        // CUSTOMER -  Prompts for customers name
        System.out.printf("%nEnter Customer Name for Reservations: ");
        String customerName = input.nextLine();



        // FLIGHT - Block gets user information for flight ledger
        System.out.printf("%nChoose Airline (Delta, American Airlines, United, SouthWest, JetBlue)%n"
                            +"(Not case-sensitive)%n%nAirline: ");
        String userAirline = input.nextLine();
        System.out.printf("%nEnter Flight Number: ");
        int reservedFlightNumber = input.nextInt();
        System.out.printf("Enter Flight Fare: $");
        double finalFlightFare = input.nextDouble(); 
        input.nextLine();

        // Create Flight object
        Flight flight = new Flight(userAirline, reservedFlightNumber, finalFlightFare);



        // HOTEL - Block gets user information for hotel ledger
        System.out.printf("%nEnter Name of Hotel: ");
        String finalHotelName = input.nextLine();
        System.out.printf("Enter days to reserve: ");
        int daysReserved = input.nextInt();
        System.out.printf("Enter lodging fee (Daily Fee): $");
        double reservationLodgeFee = input.nextDouble();

        // Create Hotel object
        Hotel hotel = new Hotel(finalHotelName, daysReserved, reservationLodgeFee);


        // RESERVATION - Creates Reservation object, passing users input via member classes
        Reservation reservation = new Reservation(customerName, flight, hotel);
        
        // Prints final state of Travel Reservation Ledger & reservation total.
        System.out.println(reservation);
        // Did not want to diviate from instructions but did have a bigDouble() initially to handle 
        // monetary amount correctly.
        System.out.printf("Reservation Total: $%.2f%n", reservation.reservationTotal());
    }
}