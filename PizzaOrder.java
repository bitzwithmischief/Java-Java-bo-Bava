import java.util.Scanner;

import javax.sound.midi.SysexMessage;

public class PizzaOrder {

    static int orderTotal = 0; // SCOPE - Available class-wide via Static
    //static int smTotal = 0, mdTotal = 0, lgTotal = 0, regCrustTotal = 0, panCrustTotal = 0, stuffedCrustTotal = 0, noTopTotal = 0, xCheeseTotal = 0, 
    static int sizeS = 8, sizeM = 12, sizeL = 16;
    static int crustReg = 0, crustPan = 2, crustStuffed = 3;
    static int noneXtra = 0, xtraCheeses = 1, topPepperoni = 2, topSausage = 2, topMushroom = 1, topOlive = 1;

    public static void main(String [] args) { // REDUNDANT, testing my understanding of scope. Weakpoint so far.
        Scanner input = new Scanner(System.in);
        customerOrder(input);
    }
    public static void customerOrder (Scanner input) { // START method customerOrder

        System.out.print("\n\nEnter # of pizzas to order (or 0 to quit)\nEnter Number of Pizzas: "); // Prompt
        int quantity = input.nextInt(); // QUANTITY ORDER LOCKDOWN, Scanner object for user input.
            for (int count = 1; quantity >= count; ++count) { // Start For Loop

                // SIZING
                System.out.printf("%nSelect Size (enter 1-3)%n1: Small ($8)   2: Medium ($12) 3: Large ($16)%nYour Selection: "); // Prompt
                int sizeSelect = input.nextInt(); // // Scanner object for user input
                // Switch block for Size Selection
                switch (sizeSelect) { // BEGIN Size Switch
                    case 1: orderTotal += sizeS; break;
                    case 2: orderTotal += sizeM; break;
                    case 3: orderTotal += sizeL; break;
                    default: System.out.println("INVALID ENTRY, MUST BE #1-3.\n");
                } // END Size Switch

                // CRUST
                System.out.printf("%nSelect Crust (enter 1-3)%n1: Regular ($0)     2: Pan Crust ($2)      3: Stuffed ($3)%nYour Selection: "); // Prompt
                int crustSelect = input.nextInt(); // Scanner object for user input
                // Switch block for Crust Selection
                switch (crustSelect) { // BEGIN Crust Switch 
                    case 1: orderTotal += crustReg; break;
                    case 2: orderTotal += crustPan; break;
                    case 3: orderTotal += crustStuffed; break;
                    default: System.out.println("INVALID ENTRY, MUST BE #1-3\n");
                }// END Crust Switch

                //TOPPINGS 
                System.out.printf("%nSelect Toppings (enter 1-6%n1: None/Just Cheese ($0)   2: Extra Cheese ($1)   3: Pepperoni ($2)%n"
                                 + "4: Sausage ($2)   5: Mushrooms ($1)   6: Olives ($1)%nYour Selection: "); // Prompt
                int topSelect = input.nextInt(); // Scanner object for user input
                //Switch block for Toppings Selection
                switch (topSelect) { // BEGIN Topping Switch
                    case 1: orderTotal += noneXtra; break;
                    case 2: orderTotal += xtraCheeses; break;
                    case 3: orderTotal += topPepperoni; break;
                    case 4: orderTotal += topSausage; break;
                    case 5: orderTotal += topMushroom; break;
                    case 6: orderTotal += topOlive; break;
                    default: System.out.println("INVALID ENTRY, MUST BE #1-6");
                } // END Toppings Switch
                
                // Order Totaling, Final Bill Display
        }// CLOSE for Loop

        System.out.printf("%n%nPizza's Ordered: %d%nOrder Total: $%d.00", quantity, orderTotal);
    }// END class customerOrder, added ".00" just for display (as all our results here are just integers)
}// END class PizzaOrder