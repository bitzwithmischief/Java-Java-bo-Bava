import java.util.Scanner;
import java.math.BigDecimal;

public class CandyShop { //BEGIN class CandyShop
    //Initiate Class-Wide variables for candy menu selection
    static BigDecimal candy1 = new BigDecimal("1.98"),
               candy2 = new BigDecimal("1.50"),
               candy3 = new BigDecimal("3.25"),
               candy4 = new BigDecimal("2.98"),
               candy5 = new BigDecimal("7.88"),
               candy6 = new BigDecimal("4.50"),
               candy7 = new BigDecimal("9.25"); //Utilizing this slowed me down a lot.


    // Set counters for each candy to track their amounts.
    static int candy1count, candy2count, candy3count, candy4count, candy5count, candy6count, candy7count;


    public static void main(String[] args) { // BEGIN 'main' method
        // Initialize Scanner object
        Scanner input = new Scanner(System.in);
        int candySelection;

        //Prompt
        System.out.println("Welcome to CoreyCandies!");
            
            // Begin while loop, takes order(s) until user enters 0 upon candy selection
            // (no option for 0)
            while (true) { // Attempted first with for loop, with using 0 for sentinal it did not work (or I failed to find a fix)
                 // Prints Full Menu
                System.out.println("-- Enter 0 to quit --");
                System.out.printf("%n-- MENU --" +
                                 "%n#1) Snickers: $1.98" +
                                 "%n#2) Sour Patch Kids: $1.50" +
                                 "%n#3) King Size Snickers: $3.25" +
                                 "%n#4) Twix: $2.98" +
                                 "%n#5) Gallon Bag of Skittles: $7.88" +
                                 "%n#6) King Size Twix: $4.50" +
                                 "%n#7) FrEsStYlE: Fill a Gallon Bag (random): $9.25");
                // Initializes variable for user input
                System.out.printf("%nEnter candy selection (or 0 to quit) -> ");
                candySelection = input.nextInt();
                
                // if statement, checks to see if user entered 0 (to quit) or not.
                if (candySelection == 0) {
                    break;
                }

                // Begin switch block, prompts user to enter candy selection to add to order.
                switch (candySelection) {
                    // Candy 1: Snickers
                    case 1:
                        System.out.printf("Candy #1 - Snickers%nEnter quantity: ");
                        candy1count = input.nextInt();
                        System.out.printf("Selected %d Snickers", candy1count);
                        break;
                    // Candy 2: Sour Patch Kids
                    case 2:
                        System.out.printf("Candy #2 - Sour Patch Kids%nEnter quantity: ");
                        candy2count = input.nextInt();
                        System.out.printf("Selected %d Sour Patch Kids", candy2count);
                        break;
                    // Candy 3: King Size Snickers
                    case 3:
                        System.out.printf("Candy #3 - King Size Snickers%nEnter quantity: ");
                        candy3count = input.nextInt();
                        System.out.printf("Selected %d King Size Snickers", candy3count);
                        break;
                    // Candy 4: Twix
                    case 4:
                        System.out.printf("Candy #4 - Twix%nEnter quantity: ");
                        candy4count = input.nextInt();
                        System.out.printf("Selected %d Twix", candy4count);
                        break;
                    // Candy 5: Gallon bag of Skittles
                    case 5:
                        System.out.printf("Candy #5 - Gallon Bag-o-Skittles%nEnter quantity: ");
                        candy5count = input.nextInt();
                        System.out.printf("Selected %d Gallon Bag-o-Skittles", candy5count);
                        break;
                    // Candy 6: King Size Snickers
                    case 6:
                        System.out.printf("Candy #6 - King Size Twix%nEnter quantity: ");
                        candy6count = input.nextInt();
                        System.out.printf("Selected %d King Size Twix", candy6count);
                        break;
                    // Candy 7: Freestyle, Fill a Gallon Bag
                    case 7:
                        System.out.printf("Candy #7 - FrEsStYlE: Fill a Gallon Bag (random)%nEnter quantity: ");
                        candy7count = input.nextInt();
                        System.out.printf("Selected %d FrEsStYlE: Fill a Gallon Bag (random)", candy7count);
                        break;
                    } // Close switch block
            } // CLOSE while loop 
        
        // Get final cost of each candy ordered (candy price {candy1-7} * number ordered {candy1-7count}
        // Took several runs to find my first misuse - candy2.multiply(candy2count) - is not legal use!
        BigDecimal candy1total = candy1.multiply(BigDecimal.valueOf(candy1count)),
                   candy2total = candy2.multiply(BigDecimal.valueOf(candy2count)),
                   candy3total = candy3.multiply(BigDecimal.valueOf(candy3count)),
                   candy4total = candy4.multiply(BigDecimal.valueOf(candy4count)),
                   candy5total = candy5.multiply(BigDecimal.valueOf(candy5count)),
                   candy6total = candy6.multiply(BigDecimal.valueOf(candy6count)),
                   candy7total = candy7.multiply(BigDecimal.valueOf(candy7count));
        
        // Initialize variable to add total COST of all candy orders
        BigDecimal absoluteTotal = candy1total.add(candy2total)
                                              .add(candy3total)
                                              .add(candy4total)
                                              .add(candy5total)
                                              .add(candy6total)
                                              .add(candy7total);


        // END OF ORDER: Provides order and total to user.
        System.out.println("\n\n-- ORDER BREAKDOWN --");
        System.out.printf("Snickers: %d%n" + // Plus Sign (+). REPEAT ISSUE! Remember!
                         "Sour Patch Kids: %d%n" +
                         "King Size Snickers: %d%n" +
                         "Twix: %d%n" +
                         "Gallon Bag-o-Skittles: %d%n" +
                         "King Size Twix: %d%n" +
                         "FrEsStYlE: Fill a Gallon Bag (random): %d%n%n" +
                         "--> TOTAL: $%.2f <--%n",
                        candy1count, candy2count, candy3count, candy4count,
                        candy5count, candy6count, candy7count, absoluteTotal);
    }// CLOSE 'main' method

}// CLOSE class CandyShop