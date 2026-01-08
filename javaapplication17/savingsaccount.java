
package javaapplication17;


public class savingsaccount extends bankaccount {
     public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited to Savings Account: " + amount);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn from Savings Account: " + amount);
        } else {
            System.out.println("Insufficient balance in Savings Account");
        }
    }
}

// Main public class (matches file name)
public class bankaacount {
    public static void main(String[] args) {

        BankAccount savings = new SavingsAccount(5000);

        savings.deposit(1000);
        savings.withdraw(2000);
        savings.showBalance();
    }
}
}
