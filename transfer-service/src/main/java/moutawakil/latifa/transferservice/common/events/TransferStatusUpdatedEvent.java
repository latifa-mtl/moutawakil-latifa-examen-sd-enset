package moutawakil.latifa.transferservice.common.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import moutawakil.latifa.transferservice.common.enums.TransferStatus;

@Getter @NoArgsConstructor @AllArgsConstructor
public class TransferStatusUpdatedEvent {
    private String id;
    private TransferStatus oldStatus;
    private TransferStatus newStatus;
}