/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cfskinner.modulefour;

/**
 *
 * @author Corey F. Skinner
 * @date 02/06/2026
 * @description:
 * Program simulates a race (similar to RedLightGreenLight). This program demonstrates how Method Overloading works
 * by using two methods of the same name but differing parameters. Prom will ask for users input 
 * (name, # of steps per round), then ask which game (playGame()). First method is a copy of the original playGame()
 * method that ends once a player hits/exceeds 30. playGame()'s overloaded method will ask the user to choose a winning limit
 * and then run a loop similar to that of the first method.
 */


import java.util.Scanner; // Importing Scanner Class
import java.util.random.RandomGenerator; // Importing Random Class


public class OverloadedMethods { // BEGIN class ProgramOne
    
    //Initialize RandomGenerator object for playGame()
    private static final RandomGenerator stepGenerator = RandomGenerator.getDefault();
    public static void main(String[] args) { // BEGIN main
        // Intialize scanner object for user input
        var userInput = new Scanner(System.in);

        //Initialize Player One Variables
        System.out.printf("Enter Player One Name: ");
        String player1name = userInput.nextLine();
        // Sets player one's "steps" they risk to take (between 1 and their number)
        System.out.printf("Enter the MAX number of steps your willing to take per turn: ");
        int player1maxSteps = userInput.nextInt();
        userInput.nextLine();

        // Initiazlize Player Two Variables
        System.out.printf("Enter Player Two Name: ");
        String player2name = userInput.nextLine();
        // Sets player two's "steps" they risk to take (between 1 and their number)
        System.out.printf("Enter the MAX number of steps your willing to take per turn: ");
        int player2maxSteps = userInput.nextInt();
        userInput.nextLine();

        // Prompt for user selection of Race Type (30 Step or Dynamically Chosen)
        System.out.printf("-- Pick Race Type --"
            + "%nRace 1: 30 Step Limit (first to 30 wins)"
            +"%nRace 2: Users Choice (you choose the limit, any positive integer).%nYour Choice: " );
        int gameChoice = userInput.nextInt();
        userInput.nextLine();

        // if statement to determine which game user chooses (what method to run)
        if (gameChoice == 1) {
            System.out.printf("Race #1 Chosen -> First to 30 steps WINS!");
            //METHOD CALL: Passes players variables, calls playGame() for game logic.
            playGame(player1name, player1maxSteps, player2name, player2maxSteps);
        } else if (gameChoice == 2) {
            System.out.printf("Race #2 Chosen -> Choose Step Distance to Win: ");
            int raceTwoDistance = userInput.nextInt();
            System.out.printf("First to %d WINS!", raceTwoDistance);
            playGame(player1name, player1maxSteps, player2name, player2maxSteps, raceTwoDistance);
        }

    } // END main

    // Begin overloaded method playGame() #1: (30 Step Threshold)
    public static void playGame(String player1name, int player1maxSteps, String player2name, int player2maxSteps) {

        // Setting player total variables to track step progress
        int player1total = 0, player2total = 0;

        // BEGIN while loop. Header uses logical AND to ensure both players are under 30 steps to continue game.
        while (player1total < 30 && player2total < 30) {
            
            System.out.printf("%n-- Begining Red Light Green Light --%n");
            // Initialze number generator variables. Sets Origin to 1, and Bound to users input of 'max steps'
            // Example, if user enters 8 as their input, number range will be from 1 to 8 only.
            // FURTHER: We must +1 to entered amount (player*maxSteps), due to the inclusive/exclusive rules used by the method
            // which is: origin <= result < bound (so it is ALWAYS one less)
            int randomstepsPlayer1 = stepGenerator.nextInt(1 , player1maxSteps + 1);
            int randomStepsPlayer2 = stepGenerator.nextInt(1 , player2maxSteps + 1);
            
            // Adds each players generated number to their respective totals.
            player1total += randomstepsPlayer1;
            player2total += randomStepsPlayer2;
            
            // Displays each iteration of the loop
            System.out.printf("%s Step Count: %d Steps%n %s Step Count: %d%n%n"
                            , player1name, player1total, player2name, player2total);
        }


        // If statement to determine end results
        if (player1total == player2total) {
            System.out.printf("TIE!%nBoth entered: %d", player1total);
        } else if (player1total >= 30) {
            System.out.printf("%n%s WINS at %d Steps", player1name, player1total);
        }  else {
            System.out.printf("%n%s WINS at %d Steps", player2name, player2total);
        }

    } // END method playGame() #1


    // BEGIN overloaded method playGame() #2: Variable Race Length (infinite Integer Threshold)
    public static void playGame(String player1name, int player1maxSteps, String player2name, 
                                int player2maxSteps, int dynamicRaceLength) {

        // Setting player total variables to track step progress
        int player1total = 0, player2total = 0;

        // BEGIN while loop. Header uses logical AND to ensure both players are under 30 steps to continue game.
        while (player1total < dynamicRaceLength && player2total < dynamicRaceLength) {
            
            System.out.printf("%n-- Begining Red Light Green Light --%n");
            // Initialze number generator variables. Sets Origin to 1, and Bound to users input of 'max steps'
            // Example, if user enters 8 as their input, number range will be from 1 to 8 only.
            int randomstepsPlayer1 = stepGenerator.nextInt(1 , player1maxSteps + 1);
            int randomStepsPlayer2 = stepGenerator.nextInt(1 , player2maxSteps + 1);
            
            // Adds each players generated number to their respective totals.
            player1total += randomstepsPlayer1;
            player2total += randomStepsPlayer2;
            
            // Displays each iteration of the loop
            System.out.printf("%s Step Count: %d Steps%n %s Step Count: %d%n%n"
                            , player1name, player1total, player2name, player2total);
        } // END while loop
    
        // If statement to determine end results
        if (player1total > player2total){
            System.out.printf("%n%s WINS at %d Steps", player1name, player1total);
        } else if (player2total > player1total ) {
            System.out.printf("%n%s WINS at %d Steps", player2name, player2total);
        }  else {
            System.out.printf("TIE!");
        } // END if statement

    } // END method playGame() #2

}  // END class 