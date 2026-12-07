package moutawakil.latifa.transferservice.query.controllers;

import lombok.AllArgsConstructor;
import moutawakil.latifa.transferservice.query.entities.Transfer;
import moutawakil.latifa.transferservice.query.queries.GetAllTransfersQuery;
import moutawakil.latifa.transferservice.query.queries.GetTransferByIdQuery;
import moutawakil.latifa.transferservice.query.queries.GetTransfersByBeneficiaryQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/transfers")
@AllArgsConstructor
public class TransferQueryController {

    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Transfer>> getAll() {
        return queryGateway.query(new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class));
    }

    @GetMapping("/byId/{id}")
    public CompletableFuture<Transfer> getById(@PathVariable String id) {
        return queryGateway.query(new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class));
    }

    @GetMapping("/byBeneficiary/{beneficiaryId}")
    public CompletableFuture<List<Transfer>> getByBeneficiary(@PathVariable String beneficiaryId) {
        return queryGateway.query(new GetTransfersByBeneficiaryQuery(beneficiaryId),
                ResponseTypes.multipleInstancesOf(Transfer.class));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }
}