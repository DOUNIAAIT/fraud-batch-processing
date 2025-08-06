package fraud_detector.repository;

import fraud_detector.model.Transaction;

import java.util.List;

public interface TransactionRepository {
    List<Transaction> findByPredictionIsNull();
    void saveAll(List<Transaction> transaction);
}
