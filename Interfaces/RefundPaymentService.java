package Interfaces;

import CheckedException.NotEnoughMoney;

@FunctionalInterface
public interface RefundPaymentService<T> {
    T refundAmount(int amount) throws NotEnoughMoney;
}
