package moutawakil.latifa.transferservice.command.controllers;

import feign.FeignException;
import lombok.AllArgsConstructor;
import moutawakil.latifa.transferservice.clients.BeneficiaryRestClient;
import moutawakil.latifa.transferservice.command.command.CreateTransferCommand;
import moutawakil.latifa.transferservice.command.command.UpdateTransferStatusCommand;
import moutawakil.latifa.transferservice.command.dto.TransferRequestDTO;
import moutawakil.latifa.transferservice.common.enums.TransferStatus;
import moutawakil.latifa.transferservice.common.exceptions.BeneficiaryNotFoundException;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/transfers")
@AllArgsConstructor
public class TransferCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;
    private BeneficiaryRestClient beneficiaryRestClient;

    @PostMapping("/create")
    public CompletableFuture<String> createTransfer(@RequestBody TransferRequestDTO request) {
        checkBeneficiaryExists(request.getBeneficiaryId());

        return commandGateway.send(new CreateTransferCommand(
                UUID.randomUUID().toString(),
                request.getBeneficiaryId(),
                request.getSourceRib(),
                request.getAmount(),
                request.getDescription(),
                LocalDateTime.now(),
                request.getType()
        ));
    }

    /** Appel OpenFeign vers beneficiary-service */
    private void checkBeneficiaryExists(String beneficiaryId) {
        if (beneficiaryId == null || beneficiaryId.isBlank())
            throw new IllegalArgumentException("Beneficiary id is required");
        try {
            beneficiaryRestClient.getBeneficiaryById(beneficiaryId);
        } catch (FeignException.BadRequest | FeignException.NotFound e) {
            throw new BeneficiaryNotFoundException(beneficiaryId);
        } catch (FeignException e) {
            throw new IllegalStateException("beneficiary-service is unavailable, try again later");
        }
    }

    @PutMapping("/execute/{id}")
    public CompletableFuture<String> execute(@PathVariable String id) {
        return updateStatus(id, TransferStatus.EXECUTED);
    }

    @PutMapping("/reject/{id}")
    public CompletableFuture<String> reject(@PathVariable String id) {
        return updateStatus(id, TransferStatus.REJECTED);
    }

    @PutMapping("/cancel/{id}")
    public CompletableFuture<String> cancel(@PathVariable String id) {
        return updateStatus(id, TransferStatus.CANCELED);
    }

    private CompletableFuture<String> updateStatus(String id, TransferStatus newStatus) {
        return commandGateway.<Object>send(new UpdateTransferStatusCommand(id, newStatus))
                .thenApply(result -> "Transfer " + id + " -> " + newStatus);
    }

    @GetMapping("/eventStore/{id}")
    public List<Object> eventStore(@PathVariable String id) {
        return eventStore.readEvents(id).asStream()
                .map(message -> (Object) message.getPayload())
                .toList();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }
}