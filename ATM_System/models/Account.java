package ATM_System.models;

import ATM_System.exceptions.ATMException;

public class Account {
    private final String accountNumber;
    private double balance;

    public Account(String accountNumber, double initialAmount)
    {
        this.accountNumber = accountNumber;
        this.balance = initialAmount;
    }

    public synchronized void debit(double amount)
    {
        if(amount > balance)
        {
            throw new ATMException("Insufficient balance: $" + balance + ", requested: $" + amount);
        }

        balance -= amount;
    }

    public synchronized void credit(double amount)
    {
        balance += amount;
    }

    public synchronized double getBalance()
    {
        return balance;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }
}
