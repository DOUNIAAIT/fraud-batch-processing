package com.fraudbatch.service.Impl;

import com.fraudbatch.model.Prediction;
import com.fraudbatch.model.Transaction;
import com.fraudbatch.service.PredictionService;
import org.springframework.stereotype.Service;
import java.util.Random;




@Service
public class PredictionServiceImpl implements PredictionService {

    private final Random random = new Random();

    public Prediction predict(Transaction transaction) {
        Prediction prediction = new Prediction();

        boolean isFraude = random.nextBoolean();

        double score = random.nextDouble();

        prediction.setFraude(isFraude);
        prediction.setScoreConfiance(score);
        prediction.setTransaction(transaction);

        return prediction;
    }
}
