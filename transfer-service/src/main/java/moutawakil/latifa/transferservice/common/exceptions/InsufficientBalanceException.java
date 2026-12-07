package moutawakil.latifa.transferservice.common.exceptions;


import java.math.BigDecimal;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(BigDecimal balance, BigDecimal amount) {
        super("Insufficient balance: balance=" + balance + " DH, requested amount=" + amount + " DH");
    }
}