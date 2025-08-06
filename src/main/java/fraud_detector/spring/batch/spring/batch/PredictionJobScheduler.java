package fraud_detector.spring.batch.spring.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PredictionJobScheduler {

    private final JobLauncher jobLauncher;
    private final Job predictionJob;

    public PredictionJobScheduler(JobLauncher jobLauncher, Job predictionJob) {
        this.jobLauncher = jobLauncher;
        this.predictionJob = predictionJob;
    }

     @Scheduled(fixedRate = 60000) //60 sec
    public void runJob() throws Exception {
        JobParameters parameters = new JobParametersBuilder()
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(predictionJob, parameters);
    }
}

