/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cfskinner.modulefour;

/**
 *
 * @author Corey F. Skinner
 * @date 02/06/2026
 * @description:
 * Program simulates a race (similar to RedLightGreenLight). Players are asked to enter their
 * names and an integer that will serve as the RANGE of possible steps they can take each turn. The first to 30
 * (or over) wins the game.
 */


import java.util.Scanner; // Importing Scanner Class
import java.util.random.RandomGenerator; // Importing Random Interface 


public class RandomNumbers { // BEGIN class ProgramOne
    
    //Initialize RandomGenerator object for playGame()
    private static final RandomGenerator stepGenerator = RandomGenerator.getDefault();
    public static void main(String[] args) { // BEGIN main
        // Intialize scanner object for user input
        var userInput = new Scanner(System.in);

        //Initialize Player One Variables
        
        System.out.printf("%n-- RED LIGHT_GREEN LIGHT --"
                + "%n First to 30 (or more) wins%n"
                + "%nEnter Player One Name: ");
        String player1name = userInput.nextLine();
        // Sets player one's "steps" they risk to take (between 1 and their number)
        System.out.printf("Enter the MAX number of steps your willing to take. You will "+
                            "take a random set of steps between 1 and your choice: ");
        int player1maxSteps = userInput.nextInt();
        userInput.nextLine();

        // Initiazlize Player Two Variables
        System.out.printf("Enter Player Two Name: ");
        String player2name = userInput.nextLine();
        // Sets player two's "steps" they risk to take (between 1 and their number)
        System.out.printf("Enter the MAX number of steps your willing to take. You will "+
                            "take a random set of steps between 1 and your choice: ");
        int player2maxSteps = userInput.nextInt();

        //METHOD CALL: Passes players variables, calls playGame() for game logic.
        playGame(player1name, player1maxSteps, player2name, player2maxSteps);

    } // END main

    // Begin method playGame()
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
        if (player1total > player2total){
            System.out.printf("%n%s WINS at %d Steps", player1name, player1total);
        } else if (player2total > player1total ) {
            System.out.printf("%n%s WINS at %d Steps", player2name, player1total);
        }  else {
            System.out.printf("TIE!");
        }

    } // END method playGame

}  // END class 