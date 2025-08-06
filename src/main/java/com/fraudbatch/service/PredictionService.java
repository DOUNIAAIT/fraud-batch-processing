package com.fraudbatch.service;

import com.fraudbatch.model.Prediction;
import com.fraudbatch.model.Transaction;

public interface PredictionService {
  Prediction predict(Transaction transaction);
}
