package moutawakil.latifa.beneficiaryservice.query.handlers;

import lombok.AllArgsConstructor;
import moutawakil.latifa.beneficiaryservice.query.entities.Beneficiary;
import moutawakil.latifa.beneficiaryservice.query.queries.GetAllBeneficiariesQuery;
import moutawakil.latifa.beneficiaryservice.query.queries.GetBeneficiaryByIdQuery;
import moutawakil.latifa.beneficiaryservice.query.repositories.BeneficiaryRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class BeneficiaryQueryHandler {

    private BeneficiaryRepository beneficiaryRepository;

    @QueryHandler
    public List<Beneficiary> on(GetAllBeneficiariesQuery query) {
        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public Beneficiary on(GetBeneficiaryByIdQuery query) {
        return beneficiaryRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Beneficiary not found: " + query.getId()));
    }
}
