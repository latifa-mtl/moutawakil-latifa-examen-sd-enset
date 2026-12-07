package moutawakil.latifa.transferservice.query.handlers;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import moutawakil.latifa.transferservice.common.events.TransferCreatedEvent;
import moutawakil.latifa.transferservice.common.events.TransferStatusUpdatedEvent;
import moutawakil.latifa.transferservice.query.entities.Transfer;
import moutawakil.latifa.transferservice.query.repositories.TransferRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class TransferEventHandler {

    private TransferRepository transferRepository;

    @EventHandler
    public void on(TransferCreatedEvent event) {
        log.info("###### TransferCreatedEvent received ######");
        transferRepository.save(new Transfer(
                event.getId(),
                event.getBeneficiaryId(),
                event.getSourceRib(),
                event.getAmount(),
                event.getDescription(),
                event.getDate(),
                event.getType(),
                event.getStatus()
        ));
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {
        log.info("###### TransferStatusUpdatedEvent received ######");
        Transfer transfer = transferRepository.findById(event.getId()).orElseThrow();
        transfer.setStatus(event.getNewStatus());
        transferRepository.save(transfer);
    }
}