package ATM_System.handlers;

import ATM_System.enums.Denomination;
import java.util.Map;

public class DenominationHandler implements CashHandler {

    private final Denomination denomination;
    private int count;
    private CashHandler nextHandler;

    public DenominationHandler(Denomination denomination, int count) {
        this.denomination = denomination;
        this.count = count;
    }

    @Override 
    public void setNextHandler(CashHandler handler) {
        this.nextHandler = handler;
    }

    @Override 
    public void dispense(int amount, Map<Denomination, Integer> result)
    {
        if(amount > 0)
        {
            int billValue = denomination.getValue();
            int billsNeeded = amount / billValue;
            int billToDispense = Math.min(billsNeeded, count);

            if(billToDispense > 0)
            {
                result.put(denomination, billToDispense);
                count -= billToDispense;
            }

            int remaining = amount - (billToDispense * billValue);
            if(remaining  > 0 && nextHandler != null)
            {
                nextHandler.dispense(remaining, result);
            }
        }
    }

    public Denomination getDenomination()
    {
        return denomination;
    }

    public int getCount()
    {
        return count;
    }

    public void addBills(int bills)
    {
        if (bills < 0)
        {
            throw new IllegalArgumentException("Bill count cannot be negative");
        }
        count += bills;
    }

}
