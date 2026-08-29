package Entities;

import java.util.List;
import java.util.Map;

import CheckedException.NotEnoughMoney;
import Entities.Cash.CashCollector;
import Entities.Cash.CashDispenser;
import Entities.Cash.CashInventory;
import Enums.Denomination;
import Enums.VendingMachineState;
import Interfaces.PaymentService;
import Interfaces.RefundPaymentService;
import Interfaces.State;
import Entities.States.IdleState;

public class VendingMachine {
    private Map<String, Slot> slotRegister;
    private State vendingMachineState;
    private List<String> selectedSlotList;
    private CashInventory cashInventory;
    private CashDispenser cashDispenser;
    private CashCollector cashCollector;
    private VendingMachineState currentState;
    private Map<Denomination, Integer> cashCollected;
    private PaymentService paymentMode;
    private RefundPaymentService<?> refundPayment;
    private int totalAmountCollected;
    private int totalAmountRefund;
    public VendingMachine(Map<String, Slot> slotRegister){
        this.slotRegister = slotRegister;
        this.cashInventory = new CashInventory();
        this.cashDispenser = new CashDispenser(cashInventory);
        this.cashCollector = new CashCollector(cashCollected);
        this.vendingMachineState = new IdleState(this);

    }

    public int getTotalAmountCollected() {
        return totalAmountCollected;
    }

    public void setTotalAmountCollected(int totalAmountCollected) {
        this.totalAmountCollected = totalAmountCollected;
    }

    public int getTotalAmountRefund() {
        return totalAmountRefund;
    }

    public void setTotalAmountRefund(int totalAmountRefunded) {
        this.totalAmountRefund = totalAmountRefunded;
    }

    public void setState(State state){
       this.vendingMachineState = state;
    }

    public void switchState(VendingMachineState state){
        this.currentState = state;
    }

    public void setPaymentMode(PaymentService paymentMode){
        this.paymentMode = paymentMode;
    }

    public void setRefundPayment(RefundPaymentService<?> refundPayment){
        this.refundPayment = refundPayment;
    }

    public List<String> getSelectedSlotList(){
        return this.selectedSlotList;
    }

    public void setSelectedSlotList(List<String> selectedSlotList){
        this.selectedSlotList = selectedSlotList;
    }

    public Map<String, Slot> getSlotRegister(){
        return this.slotRegister;
    }

    public State getVendingMachineState(){
        return this.vendingMachineState;
    }

    public VendingMachineState getCurrentState(){
        return this.currentState;
    }

    public CashInventory getCashInventory() {
        return cashInventory;
    }

    public CashDispenser getCashDispenser() {
        return cashDispenser;
    }

    public CashCollector getCashCollector() {
        return cashCollector;
    }

    public PaymentService getPaymentMode() {
        return paymentMode;
    }

    public RefundPaymentService<?> getRefundPayment() {
        return refundPayment;
    }

    public void reset() {
        this.selectedSlotList.clear();
        this.vendingMachineState = new IdleState(this);
        this.currentState = VendingMachineState.IDLE;
        this.paymentMode = null;
        this.refundPayment = null;
    }

    public void selectProduct(String slotCode) {
        vendingMachineState.selectProduct(slotCode);
    }

    public void selectPaymentMode(Enums.PaymentType paymentMode) {
        vendingMachineState.selectPaymentMode(paymentMode);
    }

    public void initiatePayment(int amount) {
        vendingMachineState.initiatePayment(amount);
    }

    public void cancel() {
        vendingMachineState.cancel();
    }

    public List<Product> dispense() {
        return vendingMachineState.dispense();
    }

    public <T> T refund(int refundAmount) throws NotEnoughMoney {
        return vendingMachineState.refund(refundAmount);
    }

    public Map<Denomination, Integer> getCashCollected() {
        return cashCollected;
    }

    public void setCashCollected(Map<Denomination, Integer> cashCollected) {
        this.cashCollected = cashCollected;
    }

    
}
