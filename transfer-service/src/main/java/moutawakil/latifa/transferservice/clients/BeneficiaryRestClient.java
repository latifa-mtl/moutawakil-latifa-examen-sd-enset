package moutawakil.latifa.transferservice.clients;

import moutawakil.latifa.transferservice.clients.model.BeneficiaryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "beneficiary-service", url = "${clients.beneficiary-service.url:}")
public interface BeneficiaryRestClient {

    @GetMapping("/queries/beneficiaries/byId/{id}")
    BeneficiaryDTO getBeneficiaryById(@PathVariable("id") String id);
}