package fraud_detector.spring.batch.spring.batch.repository;

import fraud_detector.spring.batch.spring.batch.model.Transaction;

import java.util.List;

public interface TransactionRepository {
    List<Transaction> findByPredictionIsNull();
    void saveAll(List<Transaction> transaction);
}
