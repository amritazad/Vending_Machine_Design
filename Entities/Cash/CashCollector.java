package Entities.Cash;
import java.util.Map;

import Enums.Denomination;

public class CashCollector {
    Map<Denomination, Integer> cashCollected;
    int amountCollected;

    public CashCollector(Map<Denomination, Integer> cashCollected){ 
        this.cashCollected = cashCollected;
        this.amountCollected = 0;
    }


    public int collectCash(){
        for(Denomination amount : cashCollected.keySet()){ 
            int count = cashCollected.get(amount);
            amountCollected += count * amount.getValue();
        }
        return amountCollected;
        
    }
    
}
