package com.fraudbatch.config;


import com.fraudbatch.batch.TransactionItemReader;
import com.fraudbatch.model.Transaction;
import com.fraudbatch.batch.PredictionItemProcessor;
import com.fraudbatch.batch.PredictionItemWriter;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Value("${sechdule.page-size:1000}")
    private int pageSize;

    @Value("${sechdule.chunk-size:1000}")
    private int chunkSize;

    @Bean
    public Step predictionStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            TransactionItemReader transactionItemReader,
            PredictionItemProcessor processor,
            PredictionItemWriter writer) {

        return new StepBuilder("predictionStep", jobRepository)
                .<Transaction, Transaction>chunk(chunkSize, transactionManager)
                .reader(transactionItemReader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job predictionJob(JobRepository jobRepository, Step predictionStep) {
        return new JobBuilder("predictionJob", jobRepository)
                .start(predictionStep)
                .build();
    }
}

