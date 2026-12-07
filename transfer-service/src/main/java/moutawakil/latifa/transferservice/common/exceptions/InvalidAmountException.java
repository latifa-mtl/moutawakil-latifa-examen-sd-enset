package moutawakil.latifa.transferservice.common.exceptions;


import java.math.BigDecimal;

public class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(BigDecimal amount) {
        super("Invalid amount: " + amount + ". The amount must be strictly greater than 100 DH");
    }
}