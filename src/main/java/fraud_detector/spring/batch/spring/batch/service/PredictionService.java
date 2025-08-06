package fraud_detector.spring.batch.spring.batch.service;

import fraud_detector.spring.batch.spring.batch.model.Prediction;
import fraud_detector.spring.batch.spring.batch.model.Transaction;

public interface PredictionService {
  Prediction predict(Transaction transaction);
}
