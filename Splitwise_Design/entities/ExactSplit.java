package Splitwise_Design.entities;

public class ExactSplit extends Split {
    public ExactSplit(String userId, double amount) {
        super(userId);
        setAmount(amount);
    }
}
