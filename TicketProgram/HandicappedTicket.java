public class HandicappedTicket extends Ticket {
    private static final double TICKET_CHARGE = 100.00;
    private static final String TICKET_NAME = "Handicapped Parking Ticket";

    public HandicappedTicket(String tag, String carMake, String carModel, String carColor) {
        super(tag, carMake, carModel, carColor);
    }

    public double getCharge() { return TICKET_CHARGE; }

    public static String getTicketName() { return TICKET_NAME; }

    @Override
    public void printTicket() {
        System.out.println("Illegal parking in handicapped parking space.");
        System.out.printf("-> %s Fine: <-%n%nVehicle Tag: "
                            + "%s%nVehicle Make: %s%nVehicle Model: %s%nVehicle Color: %s%n"
                            + "Ticket Fine: $%.2f%n", TICKET_NAME, getTag(), getCarMake(), 
                            getCarModel(), getCarColor(), TICKET_CHARGE);
    }
}