package fraud_detector.config;

import fraud_detector.batch.PredictionItemProcessor;
import fraud_detector.batch.PredictionItemWriter;
import fraud_detector.batch.TransactionItemReader;
import fraud_detector.model.Transaction;
import fraud_detector.repository.TransactionRepository;
import fraud_detector.service.PredictionService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableBatchProcessing
public class PredictionBatchConfig {

    @Autowired
    public JobBuilderFactory jobBuilderFactory;

    @Autowired
    public StepBuilderFactory stepBuilderFactory;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private PredictionService predictionService;

    @Bean
    public Job predictionJob(Step predictionStep) {
        return jobBuilderFactory.get("predictionJob")
                .start(predictionStep)
                .build();
    }

    @Bean
    public Step predictionStep() {
        return stepBuilderFactory.get("predictionStep")
                .<Transaction, Transaction>chunk(5)
                .reader(transactionItemReader())
                .processor(transactionItemProcessor())
                .writer(transactionItemWriter())
                .build();
    }

    @Bean
    public ItemReader<Transaction> transactionItemReader() {
        return new TransactionItemReader(transactionRepository);
    }

    @Bean
    public ItemProcessor<Transaction, Transaction> transactionItemProcessor() {
        return new PredictionItemProcessor(predictionService);
    }

    @Bean
    public ItemWriter<Transaction> transactionItemWriter() {
        return new PredictionItemWriter(transactionRepository);
    }
}




