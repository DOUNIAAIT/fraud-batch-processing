package fraud_detector.spring.batch.spring.batch;

import fraud_detector.spring.batch.spring.batch.model.Transaction;
import fraud_detector.spring.batch.spring.batch.repository.TransactionRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;

import java.util.ArrayList;
import java.util.List;

public class PredictionItemWriter implements ItemWriter<Transaction> {
    // injecte le repository pour sauvegarder en BDD.
    private final TransactionRepository transactionRepository;

    public PredictionItemWriter(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void write(Chunk<? extends Transaction> chunk) {
        List<Transaction> transactions = new ArrayList<>(chunk.getItems());
        transactionRepository.saveAll(transactions);
    }

}

