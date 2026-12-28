package ATM_System.handlers;

import ATM_System.enums.*;
import java.util.Map;

public interface CashHandler {
    void setNextHandler(CashHandler handler);
    void dispense(int amount, Map<Denomination, Integer> result);
}
