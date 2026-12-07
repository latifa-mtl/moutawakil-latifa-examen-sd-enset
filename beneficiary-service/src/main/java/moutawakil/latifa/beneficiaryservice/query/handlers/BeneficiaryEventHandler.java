package moutawakil.latifa.beneficiaryservice.query.handlers;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import moutawakil.latifa.beneficiaryservice.common.events.BeneficiaryCreatedEvent;
import moutawakil.latifa.beneficiaryservice.common.events.BeneficiaryUpdatedEvent;
import moutawakil.latifa.beneficiaryservice.query.entities.Beneficiary;
import moutawakil.latifa.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class BeneficiaryEventHandler {

    private BeneficiaryRepository beneficiaryRepository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("###### BeneficiaryCreatedEvent received ######");
        beneficiaryRepository.save(new Beneficiary(
                event.getId(),
                event.getFirstName(),
                event.getLastName(),
                event.getRib(),
                event.getPersonType()
        ));
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent event) {
        log.info("###### BeneficiaryUpdatedEvent received ######");
        Beneficiary beneficiary = beneficiaryRepository.findById(event.getId()).orElseThrow();
        beneficiary.setFirstName(event.getFirstName());
        beneficiary.setLastName(event.getLastName());
        beneficiary.setRib(event.getRib());
        beneficiary.setPersonType(event.getPersonType());
        beneficiaryRepository.save(beneficiary);
    }
}
