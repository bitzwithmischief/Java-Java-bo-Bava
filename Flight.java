/**
 * @author Corey F. Skinner
 * @date 02/20/2026
 * @description: Flight class provides logic for validating users input is within the array of choices 
 * (airline choice), and creating an invoice for the stay. Creates a full and non-parameterized constructor, 
 * set and get methods for each variable, along with an overriden toString method to format the displaying 
 * of the objects contents.
 */

public class Flight { 

    // Declare array containing airline choices, keeping it short for speed/simplicity.
    // Need EXTREME practice with fully getting the scope of static/private/protected
    private final static String AVAILABLE_AIRLINES[] = {"Delta", "American Airlines", "United", "SouthWest", "JetBlue"};

    // Declaring private variables for flight information
    private String airlineChoice; 
    private int flightNumber;
    private double flightFare;

    // CLASS-wide loop, checks to make sure that airline is of the correct choices
    public static boolean isAllowedAirline(String airlineChoice) {
        for (String airline : AVAILABLE_AIRLINES) { // compares choice to the array
            if (airline.equalsIgnoreCase(airlineChoice)) // use of String method to compare it against the array choices (ignoring case as this is of no concern)
                return true;
        }
        return false;
    }

    // Parameterized Argument Constructor
    public Flight(String airlineChoice, int flightNumber, double flightFare) {
        if (!isAllowedAirline(airlineChoice)) {
            throw new IllegalArgumentException("Bad airline entry: Please enter one of the given airlines (not case-sensitve)");
        }
        if (flightNumber < 0 || flightFare < 0.00) {
            throw new IllegalArgumentException("Bad input: Enter a number greater than 0");
        }

        this.airlineChoice = airlineChoice;
        this.flightNumber = flightNumber;
        this.flightFare = flightFare;
    }

        // No-argument constructor
    public Flight() {
        this.airlineChoice = "Not Provided";
        this.flightNumber = 0;
        this.flightFare = 0.00;
    }

    // SETTER & GETTER for Airline Choice
    public void setAirline(String airlineChoice) { this.airlineChoice = airlineChoice; }
    
    public String getAirline() { return airlineChoice; }
    
    // SETTER & GETTER for Flight Number
    public void setFlightNumber (int flightNumber) { this.flightNumber = flightNumber; }
    public int getFlightNumber() { return flightNumber; }

    // SETTER & GETTER for Flight Fare
    public void setFare (double flightFare) { this.flightFare = flightFare; }
    public double getFare() { return flightFare; }

    @Override
    public String toString() {
        return String.format("%nairline: %s%nFlightNumber: %d%nflightFare: %s%n"
            ,getAirline(), getFlightNumber(), getFare());
    }

}