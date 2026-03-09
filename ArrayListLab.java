import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListLab {

    public static void main(String[] args) {
        var input = new Scanner(System.in);


        // PART A:
        System.out.println("\n:.. Enter list of three names ..:\n");
        // Initialize ArrayList object, creating an array with initial amount of three elements.
        var arrayOfNames = new ArrayList<String>(3);

        // while loop - iterates through the array, asking user for a String input until it reaches
        // the end of the array's length.
        while (arrayOfNames.size() < 3) {
            System.out.printf("Enter name %d: ", arrayOfNames.size());
            arrayOfNames.add(input.nextLine());
        }

        // PART B:
        // Using .size() get array size & printf() to display info to user.
        System.out.printf("%nCurrent number of elements in ArrayList: %d%n%n",
                         arrayOfNames.size());

        // PART C:
        // ADDITION to ARRAY: Asks user to enter two new names. For counter-controlled loop (ignoring index 0)
        // is used to iterate ONLY two times, then using add() to add new names to the array.
        System.out.println(":.. Enter two new names ..:");
        for (int counter = 1; counter < 3; ++ counter){
        System.out.printf("%nEnter new name #%d of 2: ", counter);
        arrayOfNames.add(input.nextLine());
        }
        // Prompt: Displays names added & at what index they are positioned.
        System.out.printf("%nAdded TWO names to array:%n"
                          + "   -> New at index #2: %s%n"
                          + "   -> New at index #3: %s%n"
                          , arrayOfNames.get(3)
                          , arrayOfNames.get(4));

        // PART D:
        // Displays the state of array at this point in the program.
        System.out.println("\n:.. Names Currently in Array ..:");
        for (String name : arrayOfNames) {
            System.out.printf("%s%n", name);
        }

        // PART E:
        // REMOVAL from ARRAY: User is prompted to choose one name to remove from the array.
        // If loop determines if the String name entered (contains()) matches any in the array
        // and if a match is made, it is removed (THIS IS CASE-SENSITVE, entering Corey and corey
        // will throw an error, handled in the nested 'else' statemetn.
        System.out.printf(":.. Choose a name to remove from the array ..:%n%12s(case-sensitive)%n", "");
        String removeName = input.nextLine();
        if (arrayOfNames.contains(removeName)) {
            arrayOfNames.remove(removeName);
        } else {
            System.out.println("Please enter a (case-sensitive) name within the Array");
        }

        // Displays the FINAL state of display after all changes have been made.
        System.out.printf("%n:.. FINAL STATE OF ARRAY ..:%n%n");
        for (String name : arrayOfNames) {
            System.out.printf("%s%n", name);
        }
    }
}