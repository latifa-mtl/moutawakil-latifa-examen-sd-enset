package moutawakil.latifa.transferservice.command.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import moutawakil.latifa.transferservice.common.enums.TransferType;

import java.math.BigDecimal;

@Data @NoArgsConstructor @AllArgsConstructor
public class TransferRequestDTO {
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private TransferType type;
}