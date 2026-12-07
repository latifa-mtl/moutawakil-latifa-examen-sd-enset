package moutawakil.latifa.transferservice.query.queries;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @NoArgsConstructor @AllArgsConstructor
public class GetTransfersByBeneficiaryQuery {
    private String beneficiaryId;
}
