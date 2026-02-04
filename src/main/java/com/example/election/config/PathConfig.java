package com.example.election.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class PathConfig {

    @Value("${app.base-dir}")
    private String baseDir;

    public File jobDir(String jobId) {
        return new File(baseDir, "jobs/" + jobId);
    }

    public File inputDir(String jobId) {
        return new File(jobDir(jobId), "input");
    }

    public File workDir(String jobId) {
        return new File(jobDir(jobId), "work");
    }

    public File outputDir(String jobId) {
        return new File(jobDir(jobId), "output");
    }
}
