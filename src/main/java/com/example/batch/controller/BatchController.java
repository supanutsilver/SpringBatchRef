package com.example.batch.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/batch")
public class BatchController {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job importPersonJob;

    @PostMapping("/start")
    public ResponseEntity<Map<String, String>> startBatchJob() {
        Map<String, String> response = new HashMap<>();
        
        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("startAt", System.currentTimeMillis())
                    .toJobParameters();
            
            jobLauncher.run(importPersonJob, jobParameters);
            
            response.put("status", "success");
            response.put("message", "Batch job started successfully");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to start batch job: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> getBatchStatus() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "ready");
        response.put("message", "Batch service is running");
        return ResponseEntity.ok(response);
    }
}
