public class BankAccount
{
    // 1.variables
    private String account_no,account_holder_name;
    private double balance;

    //2.Constructor
    public BankAccount(String account_no,String account_holder_name,double balance)
    {
        this.account_holder_name=account_holder_name;
        this.account_no=account_no;
        this.balance=balance;
    }

    public BankAccount() {
    }

    //3. Methods
    public void Diposit(double amount)
    {
        balance+=amount;
        System.out.println(amount+" Rs. Diposit \n"+balance+" Rs Total Balance");
    }
    public void Withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Balance is Insufficient To Withdraw");
        } else {
            balance -= amount;
            System.out.println(amount + " Rs. Withdrawed /n" + balance + " Rs Total Balance");

        }
    }
    public void Display()
    {
        System.out.println(balance+" Rs Total Balance");
    }
}