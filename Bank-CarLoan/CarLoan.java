public class CarLoan implements iMailable {
    private String name;
    private double amountOwed;
    private double rate;
    private double monthlyPayment;

    public CarLoan (String name, double amountOwed, double rate, double monthlyPayment) {
        this.name = name;
        this.amountOwed = amountOwed;
        this.rate = rate;
        this.monthlyPayment = monthlyPayment;
    }

    @Override
    public void printStatement(){
        System.out.printf("CAR LOAN STATEMENT:%nName: %s%nAmount Owed: %.2f%n"
                            +"Loan Rate: %.2f%nMontly Payment: %.2f%n", name, amountOwed,
                            rate, monthlyPayment);
    }
}