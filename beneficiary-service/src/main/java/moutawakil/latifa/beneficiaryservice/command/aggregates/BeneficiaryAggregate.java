package moutawakil.latifa.beneficiaryservice.command.aggregates;

import moutawakil.latifa.beneficiaryservice.command.command.CreateBeneficiaryCommand;
import moutawakil.latifa.beneficiaryservice.command.command.UpdateBeneficiaryCommand;
import moutawakil.latifa.beneficiaryservice.common.enums.PersonType;
import moutawakil.latifa.beneficiaryservice.common.events.BeneficiaryCreatedEvent;
import moutawakil.latifa.beneficiaryservice.common.events.BeneficiaryUpdatedEvent;
import moutawakil.latifa.beneficiaryservice.common.exceptions.InvalidRibException;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    protected BeneficiaryAggregate() {
        // required by Axon
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        checkBusinessRules(command.getFirstName(), command.getLastName(),
                command.getRib(), command.getPersonType());

        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.getId();
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }

    @CommandHandler
    public void handle(UpdateBeneficiaryCommand command) {
        checkBusinessRules(command.getFirstName(), command.getLastName(),
                command.getRib(), command.getPersonType());

        AggregateLifecycle.apply(new BeneficiaryUpdatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryUpdatedEvent event) {
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }

    // ---------- business rules ----------

    private void checkBusinessRules(String firstName, String lastName, String rib, PersonType personType) {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name is required");
        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("Last name is required");
        if (personType == null)
            throw new IllegalArgumentException("Person type is required (PHYSICAL or LEGAL)");
        if (!callRibValidationService(rib))
            throw new InvalidRibException(rib);
    }

    /**
     * POC: simulates the response of the REST service in charge of RIB validation.
     * Rule: a Moroccan RIB has exactly 24 digits and cannot be all zeros.
     */
    private boolean callRibValidationService(String rib) {
        if (rib == null) return false;
        if (!rib.matches("\\d{24}")) return false;
        return !rib.matches("0+");
    }
}
