package fraud_detector.repository;

import fraud_detector.model.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PredictionRepository  extends JpaRepository<Prediction,Integer> {
}
