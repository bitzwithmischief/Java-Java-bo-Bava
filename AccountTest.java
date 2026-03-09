 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package cfskinner.moduletwo; // THIS RIGHT HERE CASUED ME SO MUCH HEADACHE!!

/**
 *
 * @author coreyskinner
 * @date STARTED 1/22 - FINISHED 1/25
 * EXTREME issues with NetBeans caused pretty much the entire 24th trying to fix a parsing issue.
 * Bad documentation when looking up fixes with Maven projects and the POM file.
 */


import java.util.Scanner;

public class AccountTest {
   public static void main(String[] args) {
      Account account1 = new Account("Jane Green", 50.00); // account1 object creation
      Account account2 = new Account("John Blue", -7.53);  // account2 object creation

      // display initial balance of each object
      System.out.printf("%s balance: $%.2f%n",
         account1.getName(), account1.getBalance()); 
      System.out.printf("%s balance: $%.2f%n%n",
         account2.getName(), account2.getBalance()); 

      // create a Scanner to obtain input from the command window
      Scanner input = new Scanner(System.in);

      
      // DEPOSIT METHOD for Account1
      System.out.print("Enter deposit amount for account1: "); // prompt user for deposit amount
      double depositAmount = input.nextDouble(); // obtain user input (deposit amount)
      System.out.printf("%nadding %.2f to account1 balance%n%n", 
         depositAmount); // Message to user 
      account1.deposit(depositAmount); // add to account1's balance
      
      // WITHDRAWAL METHOD for Account1
      System.out.print("Enter withdrawal ammount (0 if none): "); // Prompt
      double withdrawAmount = input.nextDouble(); // Obtain user input for account1
      System.out.printf("%nWithdrawing %.2f from account1's balance%n%n", withdrawAmount); // Message 
      account1.withdraw(withdrawAmount); // call withdraw method - subtract from account1 balance
      
      
      // DEPOSIT METHOD for Account2
      System.out.print("Enter deposit amount for account2: "); // prompt
      depositAmount = input.nextDouble(); // obtain user input
      System.out.printf("%nadding %.2f to account2 balance%n%n", depositAmount);
      account2.deposit(depositAmount); // add to account2 balance

      // WITHDRAW METHOD for Account2
      System.out.print("Enter withdrawal ammount (0 if none): "); // Prompt withdrawal input
      withdrawAmount = input.nextDouble(); // Obtain user input for account2
      System.out.printf("%nWithdrawing %.2f from account1's balance%n%n", withdrawAmount); // Message
      account2.withdraw(withdrawAmount); // withdraw method - subtract from account2 balance
      
      // display balances
      System.out.printf("%s balance: $%.2f%n",
         account1.getName(), account1.getBalance()); // Display account1
      System.out.printf("%s balance: $%.2f%n%n",
         account2.getName(), account2.getBalance()); // Display account2
   } 
}