
package com.mycompany.app;

import org.jobrunr.scheduling.BackgroundJob;
import org.jobrunr.scheduling.JobScheduler;
import org.jobrunr.configuration.JobRunr;
import org.jobrunr.storage.InMemoryStorageProvider;
import org.jobrunr.utils.mapper.jackson.JacksonJsonMapper;

public class SimpleJobRunrExample {

    public static void main(String[] args) {
        // Initialize JobRunr with an in‑memory storage provider
        JobScheduler jobScheduler = JobRunr.configure()
            .useJsonMapper(new JacksonJsonMapper()) 
            .useStorageProvider(new InMemoryStorageProvider())
            .useBackgroundJobServer()
            .initialize()
            .getJobScheduler();

        // Enqueue a simple “fire‑and‑forget” background job
        BackgroundJob.enqueue(() -> System.out.println("Hello from JobRunr background job!"));

        // Optionally keep the application alive for a little while so the job can run
        try {
            Thread.sleep(5_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Shut down the job server gracefully (if your application terminates)
        jobScheduler.shutdown();
    }
}
