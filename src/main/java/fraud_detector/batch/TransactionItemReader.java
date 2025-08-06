package fraud_detector.batch;

import fraud_detector.model.Transaction;
import fraud_detector.repository.TransactionRepository;
import org.springframework.batch.item.ItemReader;

import java.util.List;

public class TransactionItemReader implements ItemReader<Transaction> {
    private final List<Transaction> transactions;
    private int nextIndex;

    public TransactionItemReader(TransactionRepository transactionRepository) {
        // Filtrer les transactions sans prédiction
        this.transactions = transactionRepository.findByPredictionIsNull();
        this.nextIndex = 0;
    }

    @Override
    public Transaction read() throws Exception {
        if (nextIndex < transactions.size()) {
            return transactions.get(nextIndex++);
        } else {
            return null;
        }
    }
}

