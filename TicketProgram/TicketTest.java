import java.util.Scanner;

public class TicketTest {
    
    public static void main(String[] args) {

        var input = new Scanner(System.in);
        // Create empty array for storing tickets of all types
        // To the user, 0 is being obfuscated for simplicity. The loop will find correct type of ticket via 
        // association of entered int to what type the int represents. First attempt was at index-mathching
        // but this became overly complex and long, leading to revision.
        Ticket[] tickets = new Ticket[4];
            tickets[0] = new TimeExpiredTicket("DNS-053", "Ford", "Fusion", "Green");
            tickets[1] = new HandicappedTicket("SMB-445", "Mercedes-Benz", "G-Wagon", "Silver");
            tickets[2] = new FireLaneTicket("SSH-022", "GMC", "Terrain", "White");

        
        System.out.printf("Enter choice for tickets to view(0-3):%n[1] Time Meter Expiration%n"
                            + "[2] Handicapped Parking%n[3] Fire Lane Parking Violations%nCHOICE: ");
        int userChoice = input.nextInt();
        System.out.println();
        
        // putInNotes -> boolean match via for loop through array to match users int input to the correct array OBJECT to display
        for (Ticket ticketType : tickets) { boolean ticketMatch = 
                                            (userChoice == 1 && ticketType instanceof TimeExpiredTicket)
                                            || (userChoice == 2 && ticketType instanceof HandicappedTicket)
                                            || (userChoice == 3 && ticketType instanceof FireLaneTicket);

        // The absolute devil this line...
        // if loop: takes the result of above for loops boolean, for those that are 'true', takes their resulting
        // String to match with those in the array and polymorphically call their individual printTicket() methods
        // (overridden superclass method)
        if (ticketMatch) {
            ticketType.printTicket();
        }
        }
    }
}