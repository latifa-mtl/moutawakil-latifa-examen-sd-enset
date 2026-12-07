package moutawakil.latifa.beneficiaryservice.command.command;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import moutawakil.latifa.beneficiaryservice.common.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @NoArgsConstructor @AllArgsConstructor
public class CreateBeneficiaryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;
}
