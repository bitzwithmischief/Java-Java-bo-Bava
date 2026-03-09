public class Bank {
    public static void main(String[] args) {

        // Instantiate empty iMailable array.
        iMailable[] mailrun = new iMailable[2];

        mailrun[0] = new Account("Corey Skinner", 2400.00);
        mailrun[1] = new CarLoan("Corey Skinner", 6000.00, 0.4, 300);

        for (iMailable aMail : mailrun) {
            aMail.printStatement();
            System.out.println();
        }
    }
}
