package ATM_System.models;

import ATM_System.enums.*;

public class Transation {
    private final String id;
    private final TransationType type;
    private final double amount;
    private final String accountNumber;
    private final String timeStamp;

    public Transation(String id, TransationType type, double amount, String accountNumber)
    {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.timeStamp = java.time.LocalDateTime.now().toString();
    }

    public String getId()
    {
        return id;
    }

    public TransationType getType()
    {
        return type;
    }

    public double getAmount()
    {
        return amount;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }

    public String getTimeStamp()
    {
        return timeStamp;
    }

    @Override 
    public String toString()
    {
        return "Transaction ID: " + id + ", Type: " + type + ", Amount: $" + amount + ", Account Number: " + accountNumber + ", Timestamp: " + timeStamp;
    }
}
