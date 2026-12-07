package moutawakil.latifa.beneficiaryservice.query.repositories;


import moutawakil.latifa.beneficiaryservice.query.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, String> {
}