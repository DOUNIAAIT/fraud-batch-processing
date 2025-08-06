package com.fraudbatch.batch;

import com.fraudbatch.model.Transaction;
import com.fraudbatch.repository.TransactionRepository;
import org.springframework.batch.item.ItemReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.Iterator;

@Component
public class TransactionItemReader implements ItemReader<Transaction> {
    private final TransactionRepository transactionRepository;
    private final int pageSize;
    private int currentPage = 0;
    private Iterator<Transaction> currentIterator;

    public TransactionItemReader(TransactionRepository transactionRepository,
                                 @Value("${sechdule.page-size:1000}") int pageSize) {
        this.transactionRepository = transactionRepository;
        this.pageSize = pageSize;
    }

    @Override
    public Transaction read() {
        if (currentIterator == null || !currentIterator.hasNext()) {
            // Fetch next page from the database
            Page<Transaction> page = transactionRepository.findByPredictionIsNull(
                    PageRequest.of(currentPage++, pageSize));
            if (page.isEmpty()) {
                return null; // No more data, signals end of reading
            }
            currentIterator = page.iterator();
        }
        return currentIterator.hasNext() ? currentIterator.next() : null;
    }
}


