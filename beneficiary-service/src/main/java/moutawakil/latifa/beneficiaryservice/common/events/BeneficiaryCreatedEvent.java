package moutawakil.latifa.beneficiaryservice.common.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import moutawakil.latifa.beneficiaryservice.common.enums.PersonType;

@Getter @NoArgsConstructor @AllArgsConstructor
public class BeneficiaryCreatedEvent {
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
