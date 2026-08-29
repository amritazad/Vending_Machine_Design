package Entities.Cash;

import java.util.Map;

import CheckedException.NotEnoughMoney;
import Entities.VendingMachine;
import Enums.Denomination;
import Interfaces.RefundPaymentService;

public class CashRefundService implements RefundPaymentService<Map<Denomination, Integer>> {
    private CashDispenser cashDispenser;
    public CashRefundService(VendingMachine vendingMachine) {
        this.cashDispenser = new CashDispenser(vendingMachine.getCashInventory());
    }

    @Override
    public Map<Denomination, Integer> refundAmount(int amount) throws NotEnoughMoney {
        return cashDispenser.calculateRefundDenomination(amount);
    }
    
}
