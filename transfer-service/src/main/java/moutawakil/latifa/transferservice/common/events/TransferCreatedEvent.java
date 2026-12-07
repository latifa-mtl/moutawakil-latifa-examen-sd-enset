package moutawakil.latifa.transferservice.common.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import moutawakil.latifa.transferservice.common.enums.TransferStatus;
import moutawakil.latifa.transferservice.common.enums.TransferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @NoArgsConstructor @AllArgsConstructor
public class TransferCreatedEvent {
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;
}
