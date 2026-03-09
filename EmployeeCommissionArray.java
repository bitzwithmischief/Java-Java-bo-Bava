import java.util.Scanner;

public class EmployeeCommissionArray { // Begin class 

// HELPER METHOD: Creates double array of 11 elements (ignoring index 0), array will hold 10 doubles entered by user.
    public static double[] SalesArray(Scanner input) { // Begin method SalesArray()

        double[] sales = new double[11]; // Sales array initializer
        
        // for loop. Iterates through indexes 1-11, prompting user for (double) input at each index.
        for (int index = 1; index < sales.length; ++index){
            System.out.printf("Enter sales amount for Employee %d: ", index);
            // Adds user input to the current index pointed to 'sales' array by 'index'
            sales[index] = input.nextDouble(); 
        }
        System.out.printf("%n%n");
        return sales; // return array sales, indexes 1-11 now contain raw sales data.
    } // End method SalesArray()

// HELPER METHOD #2
// SalaryArray first for loop iterates through array 'sales', for each index calculates the 
// commission from sales (at its current index), stores result in new double array 'commissions' 
// then display the information for that sale.
    public static double[] SalaryArray(double[] sales) { // Begin method SalaryArray()
        double[] commissions = new double[sales.length];
        double[] salaries = new double[commissions.length];

        for (int index = 1; index < sales.length; ++index) {
            double commission = sales[index] * 0.065;
            commissions[index] = commission;
            System.out.printf("Commission for $%.2f is $%.2f%n", sales[index], commission);
        }
        System.out.printf("%n%n");
        
// For loop: 
// Iterates through array 'commissions', for each index value it will add weekly base-pay ($500) 
// giving the employee full weekly salary to that respective index. Outputs Salaries to user.
        for (int index = 1; index < commissions.length; ++index) {
            double salary = commissions[index] + 500;
            salaries[index] = salary;
            System.out.printf("Salary for Employee %d: %.2f%n", index, salaries[index]);
        }
        return commissions;
    } // End method SalaryArray()

    // Method main. Pratcicing concept of helper methods first, main last.
    // Common for programmers to leave main with little logic, leave at end to reveal helper methods first.
    public static void main(String[] args) { // Begin main()
        Scanner input = new Scanner(System.in); // Initializing Scanner object.
        double[] sales = SalesArray(input); // METHOD CALL
        SalaryArray(sales); // METHOD CALL
        } // End main()
} // End class EmployeeCommissionArray