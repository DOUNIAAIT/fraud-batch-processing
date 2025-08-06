package fraud_detector.service;

import fraud_detector.model.Prediction;
import fraud_detector.model.Transaction;

public interface PredictionService {
  Prediction predict(Transaction transaction);
}
