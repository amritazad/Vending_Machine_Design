package Entities.States;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Interfaces.State;
import Enums.Denomination;
import Enums.PaymentType;
import Enums.VendingMachineState;
import Entities.Product;
import Entities.Slot;
import Entities.VendingMachine;

public class IdleState implements State {
    private final VendingMachine vendingMachine;
    private final List<String> selectedSlotList;
    private final Map<String, Slot> slots;

    public IdleState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
        vendingMachine.switchState(VendingMachineState.IDLE);
        vendingMachine.setSelectedSlotList(new ArrayList<String>());
        this.selectedSlotList = vendingMachine.getSelectedSlotList();
        this.slots = vendingMachine.getSlotRegister();
        vendingMachine.setTotalAmountCollected(0);
        vendingMachine.setCashCollected(new HashMap<Denomination, Integer>());
    }
    @Override
    public void selectProduct(String slotCode) throws UnsupportedOperationException {
        selectedSlotList.add(slotCode);
        if (!validateProductAvailability()) {
            throw new UnsupportedOperationException("Selected product is not available.");
        }
        vendingMachine.setState(new SelectPaymentMode(vendingMachine));
        
    }

    private boolean validateProductAvailability() {
        for (String slotCode : selectedSlotList) {
            Slot slot = slots.get(slotCode);
            if (slot == null || slot.getProduct() == null || slot.getQuantity() <= 0) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void cancel() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Please select a product!");
    }

    @Override
    public List<Product> dispense() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Please select a product!");
    }
    @Override
    public void initiatePayment(int amount) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Please select a product!");
    }
    @Override
    public void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Please select a product!");
    }
    @Override
    public <T> T refund(int refundAmount) throws UnsupportedOperationException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'refund'");
    }
    
}
