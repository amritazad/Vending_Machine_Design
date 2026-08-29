package Entities.States;

import java.util.ArrayList;
import java.util.List;

import Entities.Product;
import Entities.Slot;
import Entities.VendingMachine;
import Enums.PaymentType;
import Enums.VendingMachineState;
import Interfaces.State;

public class DispenseState implements State {
    private VendingMachine vendingMachine;

    public DispenseState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
        vendingMachine.switchState(VendingMachineState.DISPENSE);
    }

    @Override
    public void selectProduct(String slotCode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in Dispense state. Cannot select product at this stage.");
    }

    @Override
    public void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in Dispense state. Cannot select payment mode at this stage.");
    }

    @Override
    public void initiatePayment(int amount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in Dispense state. Cannot initiate payment at this stage.");
    }

    @Override
    public void cancel() throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in Dispense state. Cannot cancel at this stage.");
    }

    @Override
    public List<Product> dispense() throws UnsupportedOperationException {
        List<Product> dispensedProducts = new ArrayList<>();
        for (String slotCode : vendingMachine.getSelectedSlotList()) {
            Slot slot = vendingMachine.getSlotRegister().get(slotCode);
            if (slot != null && slot.getProduct() != null && slot.getQuantity() > 0) {
                dispensedProducts.add(slot.getProduct());
                slot.decreaseQuantity();
                
            } else {
                vendingMachine.setTotalAmountRefund(vendingMachine.getTotalAmountCollected());
                vendingMachine.setState(new RefundState(vendingMachine));
                throw new UnsupportedOperationException("Selected product is not available for dispensing.");   
            }
        }
        return dispensedProducts;   
    }

    @Override
    public <T> T refund(int refundAmount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("System is in Dispense state. Cannot refund at this stage.");
    }
}
