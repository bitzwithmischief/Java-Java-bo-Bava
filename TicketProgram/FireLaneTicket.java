public class FireLaneTicket extends Ticket {
    private static final double TICKET_CHARGE = 150.00;
    private static final String TICKET_NAME = "Fire Lane Parking Ticket";


    public FireLaneTicket(String tag, String carMake, String carModel, String carColor) {
        super(tag, carMake, carModel, carColor);
    }

    public double getCharge() { return TICKET_CHARGE; }

    @Override
    public void printTicket() {
        System.out.println("Illegal parking in space reserved for fire department.");
        System.out.printf("-> %s Fine: <-%n%nVehicle Tag: "
                            + "%s%nVehicle Make: %s%nVehicle Model: %s%nVehicle Color: %s%n"
                            + "Ticket Fine: $%.2f%n", TICKET_NAME, getTag(), getCarMake(), 
                            getCarModel(), getCarColor(), TICKET_CHARGE);
    }

}