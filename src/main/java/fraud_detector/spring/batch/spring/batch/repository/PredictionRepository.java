package fraud_detector.spring.batch.spring.batch.repository;

import fraud_detector.spring.batch.spring.batch.model.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PredictionRepository  extends JpaRepository<Prediction,Integer> {
}
