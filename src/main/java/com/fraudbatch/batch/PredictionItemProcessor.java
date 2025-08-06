package com.fraudbatch.batch;

import com.fraudbatch.model.Transaction;
import com.fraudbatch.service.PredictionService;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class PredictionItemProcessor implements ItemProcessor<Transaction, Transaction> {

    private final PredictionService predictionService;

    public PredictionItemProcessor(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @Override
    public Transaction process(Transaction transaction) {
        // Call prediction logic and set the result
        transaction.setPrediction(predictionService.predict(transaction));
        return transaction;
    }
}

