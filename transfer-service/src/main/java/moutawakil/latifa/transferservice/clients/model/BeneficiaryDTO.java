package moutawakil.latifa.transferservice.clients.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class BeneficiaryDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private String personType;
}