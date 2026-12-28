package Splitwise_Design.strategy;

import java.util.List;

import Splitwise_Design.entities.Split;

public interface SplitStrategy {
    void validate(List<Split> splits, double totalAmount);
    void calculateSplits(List<Split> splits, double totalAmount);
}
