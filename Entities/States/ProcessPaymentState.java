package Entities.States;
import java.util.List;

import Entities.Product;
import Enums.PaymentType;
import Interfaces.State;

public class ProcessPaymentState implements State{

    @Override
    public void selectProduct(String slotCode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in payment processing mode!");
    }

    @Override
    public void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in payment processing mode!");
    }

    @Override
    public void initiatePayment(int amount) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("System is already processing payment!");
    }

    @Override
    public void cancel() throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in payment processing mode!");
    }

    @Override
    public List<Product> dispense() throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in payment processing mode!");
    }

    @Override
    public <T> T refund(int refundAmount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in payment processing mode!");
    }

    
}
