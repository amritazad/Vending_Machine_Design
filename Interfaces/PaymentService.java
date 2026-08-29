package Interfaces;

import CheckedException.NotEnoughMoney;

public interface PaymentService {
    void processPayment(int payableAmount) throws NotEnoughMoney;
}
