package moutawakil.latifa.transferservice.query.handlers;

import lombok.AllArgsConstructor;
import moutawakil.latifa.transferservice.query.entities.Transfer;
import moutawakil.latifa.transferservice.query.queries.GetAllTransfersQuery;
import moutawakil.latifa.transferservice.query.queries.GetTransferByIdQuery;
import moutawakil.latifa.transferservice.query.queries.GetTransfersByBeneficiaryQuery;
import moutawakil.latifa.transferservice.query.repositories.TransferRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class TransferQueryHandler {

    private TransferRepository transferRepository;

    @QueryHandler
    public List<Transfer> on(GetAllTransfersQuery query) {
        return transferRepository.findAll();
    }

    @QueryHandler
    public Transfer on(GetTransferByIdQuery query) {
        return transferRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Transfer not found: " + query.getId()));
    }

    @QueryHandler
    public List<Transfer> on(GetTransfersByBeneficiaryQuery query) {
        return transferRepository.findByBeneficiaryId(query.getBeneficiaryId());
    }
}