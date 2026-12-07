package moutawakil.latifa.transferservice.command.aggregates;


import moutawakil.latifa.transferservice.command.command.CreateTransferCommand;
import moutawakil.latifa.transferservice.command.command.UpdateTransferStatusCommand;
import moutawakil.latifa.transferservice.common.enums.TransferStatus;
import moutawakil.latifa.transferservice.common.enums.TransferType;
import moutawakil.latifa.transferservice.common.events.TransferCreatedEvent;
import moutawakil.latifa.transferservice.common.events.TransferStatusUpdatedEvent;
import moutawakil.latifa.transferservice.common.exceptions.InsufficientBalanceException;
import moutawakil.latifa.transferservice.common.exceptions.InvalidAmountException;
import moutawakil.latifa.transferservice.common.exceptions.InvalidStateTransitionException;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

import static moutawakil.latifa.transferservice.common.enums.TransferStatus.*;

@Aggregate
public class TransferAggregate {

    // Règle métier : seul PENDING peut évoluer, les autres états sont finaux
    private static final Map<TransferStatus, Set<TransferStatus>> ALLOWED_TRANSITIONS = Map.of(
            PENDING, Set.of(EXECUTED, REJECTED, CANCELED),
            EXECUTED, Set.of(),
            REJECTED, Set.of(),
            CANCELED, Set.of()
    );

    private static final BigDecimal MIN_AMOUNT = new BigDecimal("100");

    @AggregateIdentifier
    private String id;
    private String beneficiaryId;
    private String sourceRib;
    private BigDecimal amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;

    protected TransferAggregate() {
        // requis par Axon
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        if (command.getBeneficiaryId() == null || command.getBeneficiaryId().isBlank())
            throw new IllegalArgumentException("Beneficiary id is required");
        if (command.getSourceRib() == null || command.getSourceRib().isBlank())
            throw new IllegalArgumentException("Source RIB is required");
        if (command.getType() == null)
            throw new IllegalArgumentException("Transfer type is required (NORMAL or INSTANT)");

        // Règle 1 : montant strictement supérieur à 100 DH
        if (command.getAmount() == null || command.getAmount().compareTo(MIN_AMOUNT) <= 0)
            throw new InvalidAmountException(command.getAmount());

        // Règle 2 : le solde du compte source couvre le montant
        BigDecimal balance = callBalanceService(command.getSourceRib());
        if (balance.compareTo(command.getAmount()) < 0)
            throw new InsufficientBalanceException(balance, command.getAmount());

        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType(),
                PENDING
        ));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.sourceRib = event.getSourceRib();
        this.amount = event.getAmount();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.type = event.getType();
        this.status = event.getStatus();
    }

    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {
        if (command.getNewStatus() == null)
            throw new IllegalArgumentException("New status is required");

        Set<TransferStatus> allowed = ALLOWED_TRANSITIONS.getOrDefault(this.status, Set.of());
        if (!allowed.contains(command.getNewStatus()))
            throw new InvalidStateTransitionException(this.status, command.getNewStatus());

        AggregateLifecycle.apply(new TransferStatusUpdatedEvent(
                this.id,
                this.status,
                command.getNewStatus()
        ));
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.status = event.getNewStatus();
    }

    /**
     * POC : simule la réponse du service chargé de vérifier le solde du compte source.
     * Solde simulé fixe : 10 000 DH.
     */
    private BigDecimal callBalanceService(String sourceRib) {
        return new BigDecimal("10000");
    }
}
