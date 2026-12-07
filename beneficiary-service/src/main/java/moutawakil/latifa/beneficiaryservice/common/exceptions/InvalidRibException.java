package moutawakil.latifa.beneficiaryservice.common.exceptions;


public class InvalidRibException extends RuntimeException {
    public InvalidRibException(String rib) {
        super("Invalid RIB: " + rib);
    }
}
