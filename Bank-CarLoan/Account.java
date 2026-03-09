public class Account implements iMailable {
   private String name; // instance variable 
   private double balance; // instance variable 

   // Account constructor that receives two parameters  
   public Account(String name, double balance) {
      this.name = name; // assign name to instance variable name

      // validate that the balance is greater than 0.0; if it's not,
      // instance variable balance keeps its default initial value of 0.0
      if (balance > 0.0) { // if the balance is valid
         this.balance = balance; // assign it to instance variable balance
      }
   }

   // method that deposits (adds) only a valid amount to the balance
   public void deposit(double depositAmount) {      
      if (depositAmount > 0.0) { // if the depositAmount is valid
         balance = balance + depositAmount; // add it to the balance
      } else {
          System.out.println("Incorrect input, must be greater than 0.00");
      }
   }
   
   // method to withdraw (subtract) valid inputs (0 or greater) OR amount is not greater than available balance.
   public void withdraw(double withdrawAmount) {
      if (withdrawAmount >= 0.0 ) { // If withdrawAmount is lower than zero
          balance -= withdrawAmount;
      
      } else if ( withdrawAmount > balance ) { // Validates that input is greater than balance
            System.out.println("Withdraw denied for insuficient funds."); // message
      }              
   }

   // method returns the account balance
   public double getBalance() {
      return balance; 
   } 

   // method that sets the name
   public void setName(String name) {
      this.name = name; 
   } 

   // method that returns the name
   public String getName() {
      return name; 
   }

   //
   @Override
   public void printStatement(){
      System.out.printf("%nAccount Balance for %s: $%.2f%n", name, balance);
   }
}