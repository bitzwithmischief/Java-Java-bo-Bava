/**
 * @author Corey F. Skinner
 * @date 02/20/2026
 * @description: Reservation class provides logic gathering all users input into a single formatted output.
 * Contains two constructors (non-argument and parameterized) and set/get methods for each variable, that
 * itself composed of data from other utility methods (Flight, Hotel) and and overridden toString method 
 * to display the contents of the reservation in a formatted output.
 */


public class Reservation {
    private Flight flight;
    private Hotel hotel;
    private String customerName;
    
    // Parameterized Argument Constructor
    public Reservation(String customerName, Flight flight, Hotel hotel) {
        if (customerName.isBlank() || customerName.isBlank()) {
            throw new IllegalArgumentException("No input: Please enter a name for reservation.");
        }
        this.customerName = customerName;
        this.flight = flight;
        this.hotel = hotel;
    }
    // No-Argument constructor
    public Reservation() {
        this.customerName = null;
        this.flight = flight;
        this.hotel = hotel;
    }

    // SETTERS & GETTERS
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerName() { return customerName;}

    public void setFlight(Flight flight) { this.flight = flight; }
    public Flight getFlight() { return flight;}

    public void setHotel(Hotel hotel) { this.hotel = hotel; }
    public Hotel getHotel() { return hotel; }

    public double reservationTotal() {
        double reservationTotal = flight.getFare() + hotel.costOfHotel();
        return reservationTotal;
    }
    
    // Overridden toString method. 
    @Override
    public String toString() {
        return String.format("%n..: TRAVEL ITENEARY :..%n"
                            + "%nCustomer Name: %s%nFlight Details: %s%nHotel Details: %s%n",
                            customerName, getFlight(), getHotel());
    }
}