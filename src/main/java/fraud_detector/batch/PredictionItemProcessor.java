package fraud_detector.batch;

import fraud_detector.model.Prediction;
import fraud_detector.model.Transaction;
import fraud_detector.service.PredictionService;
import org.springframework.batch.item.ItemProcessor;

public class PredictionItemProcessor implements ItemProcessor<Transaction, Transaction> {

    private final PredictionService predictionService;

    public PredictionItemProcessor(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @Override
    public Transaction process(Transaction transaction){
        Prediction prediction =predictionService.predict(transaction);// appel à ton API
        transaction.setPrediction(prediction);
        return transaction;
    }
}

