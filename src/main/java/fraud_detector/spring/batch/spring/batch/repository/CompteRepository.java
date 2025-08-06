package fraud_detector.spring.batch.spring.batch.repository;

import fraud_detector.spring.batch.spring.batch.model.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte,Long> {

}
