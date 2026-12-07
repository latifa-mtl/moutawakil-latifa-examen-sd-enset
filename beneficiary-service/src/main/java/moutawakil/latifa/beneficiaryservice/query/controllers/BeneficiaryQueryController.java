package moutawakil.latifa.beneficiaryservice.query.controllers;


import lombok.AllArgsConstructor;
import moutawakil.latifa.beneficiaryservice.query.entities.Beneficiary;
import moutawakil.latifa.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import moutawakil.latifa.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/beneficiaries")
@AllArgsConstructor
public class BeneficiaryQueryController {

    private QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>> getAll() {
        return queryGateway.query(new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class));
    }

    @GetMapping("/byId/{id}")
    public CompletableFuture<Beneficiary> getById(@PathVariable String id) {
        return queryGateway.query(new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }
}