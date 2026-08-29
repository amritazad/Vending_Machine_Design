package Entities.States;

import java.util.List;

import CheckedException.NotEnoughMoney;
import Entities.Product;
import Entities.VendingMachine;
import Enums.PaymentType;
import Interfaces.State;
import Interfaces.RefundPaymentService;

public class RefundState implements State {
    private VendingMachine vendingMachine;

    public RefundState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void selectProduct(String slotCode) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot select product in Refund state.");
    }

    @Override
    public void initiatePayment(int amount) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot initiate payment in Refund state.");
    }

    @Override
    public void cancel() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot cancel in Refund state.");
    }

    @Override
    public List<Product> dispense() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot dispense in Refund state.");
    }

    @Override
    public void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Cannot change payment mode in Refund state.");
    }

    @Override
    public <T> T refund(int refundAmount) throws NotEnoughMoney {
        return refundWithType(vendingMachine.getRefundPayment(), refundAmount);
    }

    @SuppressWarnings("unchecked")
    private static <T> T refundWithType(RefundPaymentService<?> refundPayment, int refundAmount)
            throws NotEnoughMoney {
        return (T) refundPayment.refundAmount(refundAmount);
    }
    
    
}
