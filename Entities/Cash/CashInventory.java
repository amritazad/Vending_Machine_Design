package Entities.Cash;
import java.util.HashMap;
import java.util.Map;

import CheckedException.NotEnoughMoney;
import Enums.Denomination;

public class CashInventory {
    private final Map<Denomination, Integer> inventory = new HashMap<>();
    public void addMoney(Denomination denomination, int count) {
        if(inventory.containsKey(denomination)){
            Integer invCount = inventory.get(denomination);
            inventory.replace(denomination, invCount + count);
        } else
            inventory.put(denomination, count);
    }

    public void retriveMoney(Map<Denomination, Integer> denominationReturn) throws NotEnoughMoney{
        for(Integer amount : Denomination.denominationArray) {
            Denomination denomination = Denomination.fromPaise(amount);
            Integer invCount = inventory.get(denomination);
            Integer count = denominationReturn.get(denomination);
            if(invCount == null || count  == null )
            continue;
            invCount -= count;
            inventory.replace(denomination, invCount);
        }
    }

    public Integer getAvailableCount(int denomination){
        return inventory.get(Denomination.fromPaise(denomination));
    }
}
