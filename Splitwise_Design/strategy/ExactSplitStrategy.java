package Splitwise_Design.strategy;

import java.util.List;

import Splitwise_Design.entities.Split;
import Splitwise_Design.exceptions.InvalidSplitException;

public class ExactSplitStrategy implements SplitStrategy {
    
     @Override
    public void validate(List<Split> splits, double totalAmount) {
        double sum = 0;
        for (Split split : splits) {
            sum += split.getAmount();
        }

        if (Math.abs(sum - totalAmount) > 0.01) {
            throw new InvalidSplitException(
                String.format("Exact split amounts (%.2f) don't sum to total (%.2f)", sum, totalAmount));
        }
    }

    @Override
    public void calculateSplits(List<Split> splits, double totalAmount) {
        
    }
}
