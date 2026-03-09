public class TimeExpiredTicket extends Ticket {
    public static final double TICKET_CHARGE = 50.00;
    private static final String TICKET_NAME = "Time-Expired Parking Ticket";


    public TimeExpiredTicket(String tag, String carMake, String carModel, String carColor) {
        super(tag, carMake, carModel, carColor);
    }

    @Override
    public double getCharge() { return TICKET_CHARGE; }

    @Override
    public void printTicket() {
        System.out.println("Parking Meter Expired (flat-rate)");
        System.out.printf("-> %s Fine: <-%n%nVehicle Tag: "
                            + "%s%nVehicle Make: %s%nVehicle Model: %s%nVehicle Color: %s%n"
                            + "Ticket Fine: $%.2f%n", TICKET_NAME, getTag(), getCarMake(), 
                            getCarModel(), getCarColor(), TICKET_CHARGE);
    }
    
}