package Entities.Cash;
import java.util.HashMap;
import java.util.Map;

import CheckedException.NotEnoughMoney;
import Enums.Denomination;

public class CashDispenser {
    private Map <Denomination, Integer> denominationReturn;
    private CashInventory cashInventory;

    public CashDispenser(CashInventory cashInventory){
        this.cashInventory = cashInventory;
    }

    public Map <Denomination, Integer> calculateRefundDenomination (int refundAmount) throws  NotEnoughMoney{
        denominationReturn = new HashMap<>();
        int lastInd = Denomination.denominationArray.length - 1;

        while(refundAmount >= 100){
            if(refundAmount >= 100 && lastInd < 0)
            throw new NotEnoughMoney();

            int currentAmount = Denomination.denominationArray[lastInd];
            int availableCount = cashInventory.getAvailableCount(currentAmount);
            int moneyCount = refundAmount / currentAmount;

            Denomination denomination = Denomination.fromPaise(currentAmount);

            if(moneyCount <= availableCount){
                denominationReturn.put(denomination, moneyCount);
                refundAmount = refundAmount % currentAmount;
            }else{
                refundAmount -= availableCount * currentAmount;
                denominationReturn.put(denomination, availableCount);
            }
            lastInd--;
        }
        cashInventory.retriveMoney(denominationReturn);
        return denominationReturn;
    }
}
