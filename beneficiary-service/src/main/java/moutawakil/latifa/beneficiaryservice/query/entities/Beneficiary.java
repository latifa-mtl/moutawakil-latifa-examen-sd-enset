package moutawakil.latifa.beneficiaryservice.query.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import moutawakil.latifa.beneficiaryservice.common.enums.PersonType;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Beneficiary {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    @Enumerated(EnumType.STRING)
    private PersonType personType;
}
