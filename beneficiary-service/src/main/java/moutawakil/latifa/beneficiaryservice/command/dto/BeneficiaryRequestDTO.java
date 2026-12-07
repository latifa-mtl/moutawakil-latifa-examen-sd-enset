package moutawakil.latifa.beneficiaryservice.command.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import moutawakil.latifa.beneficiaryservice.common.enums.PersonType;

@Data @NoArgsConstructor @AllArgsConstructor
public class BeneficiaryRequestDTO {
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
