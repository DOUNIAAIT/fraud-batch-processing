package com.fraudbatch.batch;

import com.fraudbatch.model.Transaction;
import com.fraudbatch.repository.TransactionRepository;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Component
public class PredictionItemWriter implements ItemWriter<Transaction> {

    private final TransactionRepository transactionRepository;

    public PredictionItemWriter(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void write(Chunk<? extends Transaction> chunk) {
        // Bulk save to the database
        transactionRepository.saveAll(chunk.getItems());
    }
}

