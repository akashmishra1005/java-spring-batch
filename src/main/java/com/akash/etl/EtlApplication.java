package com.akash.etl;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EtlApplication {

    public static void main(String[] args) {
        SpringApplication.run(EtlApplication.class, args);
    }

//    @Bean
//    public CommandLineRunner run(JobLauncher jobLauncher, Job importUserJob) {
//        return args -> {
//            System.out.println(">>> Starting ETL Job...");
//            jobLauncher.run(importUserJob, new JobParametersBuilder()
//                    .addLong("time", System.currentTimeMillis())
//                    .toJobParameters());
//        };
//    }
}

