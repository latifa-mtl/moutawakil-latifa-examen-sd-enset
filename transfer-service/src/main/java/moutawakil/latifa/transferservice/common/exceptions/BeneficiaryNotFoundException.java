package moutawakil.latifa.transferservice.common.exceptions;

public class BeneficiaryNotFoundException extends RuntimeException {
    public BeneficiaryNotFoundException(String id) {
        super("Beneficiary not found: " + id);
    }
}