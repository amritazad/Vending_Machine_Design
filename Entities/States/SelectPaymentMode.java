package Entities.States;

import java.util.List;

import Entities.Product;
import Entities.VendingMachine;
import Entities.Cash.CashPaymentMode;
import Enums.PaymentType;
import Interfaces.State;

public class SelectPaymentMode implements State {
    private VendingMachine vendingMachine;
    public SelectPaymentMode(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
        
    }
    @Override
    public void selectProduct(String slotCode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Please select a payment mode!");
    }

    @Override
    public void initiatePayment(int amount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Please select a payment mode!");
    }

    @Override
    public void cancel() throws UnsupportedOperationException {
        vendingMachine.setState(new IdleState(vendingMachine));
    }

    @Override
    public List<Product> dispense() throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Please select a payment mode!");
    }

    @Override
    public void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException {
        vendingMachine.setPaymentMode(new CashPaymentMode(vendingMachine));
        
    }
    @Override
    public <T> T refund(int refundAmount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Please select a payment mode!");
    }
    
}
