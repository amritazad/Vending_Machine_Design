package Entities.States;
import java.util.List;
import java.util.Map;

import CheckedException.NotEnoughMoney;
import Enums.PaymentType;
import Entities.Product;
import Entities.Slot;
import Entities.VendingMachine;
import Interfaces.PaymentService;
import Interfaces.State;

public class PaymentPendingState implements State {
    private VendingMachine vendingMachine;
    private Map<String, Slot> slotRegister;
    private List<Slot> selectedSlotList;
    private PaymentService paymentMode;
    public PaymentPendingState(VendingMachine vendingMachine, Map<String, Slot> slotRegister, List<Slot> selectedSlotList, PaymentService paymentMode) {
        this.vendingMachine = vendingMachine;
        this.slotRegister = slotRegister;
        this.selectedSlotList = selectedSlotList;
        this.paymentMode = paymentMode;
    }

    @Override
    public void selectProduct(String slotCode) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot select product while payment is pending.");
    }

    
    @Override
    public void cancel() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot cancel while payment is pending.");
    }

    @Override
    public List<Product> dispense() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot dispense while payment is pending.");
    }

    @Override
    public void initiatePayment(int amount) throws UnsupportedOperationException {
       try {
           paymentMode.processPayment(amount);
       } catch (NotEnoughMoney exception) {
           throw new UnsupportedOperationException(exception.getMessage(), exception);
       }
    }

    @Override
    public void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectPaymentMode'");
    }

    @Override
    public <T> T refund(int refundAmount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'refund'");
    }
    
}
