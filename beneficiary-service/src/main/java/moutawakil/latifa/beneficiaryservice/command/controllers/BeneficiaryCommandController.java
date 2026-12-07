package moutawakil.latifa.beneficiaryservice.command.controllers;

import lombok.AllArgsConstructor;
import moutawakil.latifa.beneficiaryservice.command.command.CreateBeneficiaryCommand;
import moutawakil.latifa.beneficiaryservice.command.command.UpdateBeneficiaryCommand;
import moutawakil.latifa.beneficiaryservice.command.dto.BeneficiaryRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/beneficiaries")
@AllArgsConstructor
public class BeneficiaryCommandController {

    private CommandGateway commandGateway;
    private EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createBeneficiary(@RequestBody BeneficiaryRequestDTO request) {
        return commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(),
                request.getFirstName(),
                request.getLastName(),
                request.getRib(),
                request.getPersonType()
        ));
    }

    @PutMapping("/update/{id}")
    public CompletableFuture<String> updateBeneficiary(@PathVariable String id,
                                                       @RequestBody BeneficiaryRequestDTO request) {
        return commandGateway.send(new UpdateBeneficiaryCommand(
                id,
                request.getFirstName(),
                request.getLastName(),
                request.getRib(),
                request.getPersonType()
        ));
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
