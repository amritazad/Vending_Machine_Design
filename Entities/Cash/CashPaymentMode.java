package Entities.Cash;
import java.util.HashMap;
import java.util.Map;

import CheckedException.NotEnoughMoney;
import Enums.Denomination;
import Enums.VendingMachineState;
import Interfaces.PaymentService;
import Entities.VendingMachine;
import Entities.States.DispenseState;


public class CashPaymentMode implements PaymentService {
    private int amountCollected;
    Map<Denomination, Integer> cashCollected;
    VendingMachine vendingMachine;
    
    public CashPaymentMode(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
        vendingMachine.switchState(VendingMachineState.PAYMENT_PROCESSING);
        this.amountCollected = 0;
        this.cashCollected = new HashMap<>();
        vendingMachine.setRefundPayment(new CashRefundService(vendingMachine));
    }

    @Override
    public void processPayment(int payableAmount) throws NotEnoughMoney {
        
        if (amountCollected >= payableAmount) {
            vendingMachine.setState(new DispenseState(vendingMachine));
            vendingMachine.setRefundPayment(new CashRefundService(vendingMachine));
            vendingMachine.setTotalAmountRefund(vendingMachine.getTotalAmountCollected() - payableAmount);
            
        } else {
            throw new NotEnoughMoney("Insufficient funds. Please insert more cash.");
        }
    }

    public void insertCash(Denomination denomination, Integer count) throws NotEnoughMoney {
        cashCollected.put(denomination, count);
        amountCollected = totalCash();
        vendingMachine.setTotalAmountCollected(vendingMachine.getTotalAmountCollected() + amountCollected);
        vendingMachine.setCashCollected(cashCollected);
    }

    public int totalCash(){
        int amountCollected = 0;
        for(Denomination amount : cashCollected.keySet()){ 
            int count = cashCollected.get(amount);
            amountCollected += count * amount.getValue();
        }
        return amountCollected;
        
    }
    
    
    
    
    
}
