package moutawakil.latifa.transferservice.command.controllers;


import lombok.AllArgsConstructor;
import moutawakil.latifa.transferservice.command.command.CreateTransferCommand;
import moutawakil.latifa.transferservice.command.command.UpdateTransferStatusCommand;
import moutawakil.latifa.transferservice.command.dto.TransferRequestDTO;
import moutawakil.latifa.transferservice.common.enums.TransferStatus;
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

    @PostMapping("/create")
    public CompletableFuture<String> createTransfer(@RequestBody TransferRequestDTO request) {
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
