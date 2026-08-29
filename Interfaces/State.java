package Interfaces;

import java.util.List;

import CheckedException.NotEnoughMoney;
import Entities.Product;
import Enums.PaymentType;

public interface State {
    void selectProduct(String slotCode) throws UnsupportedOperationException;
    void selectPaymentMode(PaymentType paymentMode) throws UnsupportedOperationException;
    void initiatePayment(int amount) throws UnsupportedOperationException;
    void cancel() throws UnsupportedOperationException;
    List<Product> dispense() throws UnsupportedOperationException;
    <T> T refund(int refundAmount) throws NotEnoughMoney;
}
