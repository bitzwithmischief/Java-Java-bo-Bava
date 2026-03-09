/**
 * @author Corey F. Skinner
 * @date 02/20/2026
 * @description: Hotel class provides logic for validating users input (hotel name), and creating
 * an invoice for the stay. Creates a full and non-parameterized constructor, set and get methods
 * for each variable, along with an overriden toString method to format the displaying of the objects
 * contents.
 */
public class Hotel {
    private String hotelName;
    private int daysStayed;
    private double lodgingFee;

    // Constructors w/ parameters
    public Hotel(String hotelName, int daysStayed, double lodgingFee) {
        if (hotelName.isBlank() || hotelName.isBlank()) {
            throw new IllegalArgumentException("No input, please enter name of hotel reserved.");
        }

        if (daysStayed < 0 || lodgingFee < 0) { 
            throw new IllegalArgumentException("Bad input: Please enter a number > 10");
        }

        this.hotelName = hotelName;
        this.daysStayed = daysStayed;
        this.lodgingFee = lodgingFee;
    }

    // No-Argument constructor
    public Hotel() {
        this.hotelName = "Not Provided";
        this.daysStayed = 0;
        this.lodgingFee = 0.00;
    }

    // SETTERS & GETTERS

    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public String getHotelName() { return hotelName; }

    public void setDaysStayed(int daysStayed) { this.daysStayed = daysStayed; }
    public int getDaysStayed() { return daysStayed; }

    public void setLodgeFee(double lodgingFee) { this.lodgingFee = lodgingFee; }
    public double getLodgeFee() { return lodgingFee; }

    
    public double costOfHotel() {
        return daysStayed * lodgingFee;
    }

    @Override
    public String toString() {
        return String.format("%nName of Hotel: %s%n"
                            + "Reserved Days: %s%n"
                            + "Lodging Fee: $%s%n", getHotelName(), getDaysStayed(), getLodgeFee());
    }
}