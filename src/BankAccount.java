class Bank {
    String accountHolder;
    double balance;

    void deposit(double amount) {
        balance+=amount;
        System.out.println("Deposit Successful 🎉" +
                "\n Now Your Balance is "+balance);
    }

    void withdrawl(double amount) {
        if(balance<amount){
            System.out.println("Sorry, Your Balance is Lower then the Amount" +
                    "\nYour Current Balance is "+balance);
        }else{
            balance-=amount;
            System.out.println("Withdrawal Successful 🎉" +
                    "\n Now Your Balance is "+balance);
        }
    }

    void displayBalance() {
        System.out.println("Your Current Balance is "+balance);

    }
}

public class BankAccount {
    public static void main(String[] args) {
        Bank hdfc = new Bank();
        hdfc.deposit(340);
        hdfc.withdrawl(440);
        hdfc.withdrawl(40);
        hdfc.displayBalance();



    }
}
