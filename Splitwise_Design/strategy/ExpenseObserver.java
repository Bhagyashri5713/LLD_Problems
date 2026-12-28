package Splitwise_Design.strategy;

import Splitwise_Design.entities.Expense;

public interface ExpenseObserver {
    void onExpenseAdded(Expense expense);
    void onSettlement(String fromUserId, String toUserId, double amount);
}
