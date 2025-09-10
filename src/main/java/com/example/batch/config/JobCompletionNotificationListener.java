package com.example.batch.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class JobCompletionNotificationListener implements JobExecutionListener {

    private static final Logger log = LoggerFactory.getLogger(JobCompletionNotificationListener.class);

    @Override
    public void beforeJob(JobExecution jobExecution) {
        log.info("Job {} is starting", jobExecution.getJobInstance().getJobName());
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        if (jobExecution.getStatus() == BatchStatus.COMPLETED) {
            log.info("Job {} completed successfully", jobExecution.getJobInstance().getJobName());
            log.info("Job execution time: {} ms", 
                    java.time.Duration.between(jobExecution.getStartTime(), jobExecution.getEndTime()).toMillis());
        } else {
            log.error("Job {} failed with status: {}", 
                    jobExecution.getJobInstance().getJobName(), 
                    jobExecution.getStatus());
        }
    }
}
