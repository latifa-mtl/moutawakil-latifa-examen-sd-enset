package moutawakil.latifa.transferservice.common.exceptions;


import moutawakil.latifa.transferservice.common.enums.TransferStatus;

public class InvalidStateTransitionException extends RuntimeException {
    public InvalidStateTransitionException(TransferStatus from, TransferStatus to) {
        super("Invalid state transition: " + from + " -> " + to);
    }
}
