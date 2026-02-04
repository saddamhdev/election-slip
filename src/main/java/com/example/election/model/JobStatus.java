package com.example.election.model;

public class JobStatus {

    public enum State {
        PENDING,
        RUNNING,
        DONE,
        FAILED
    }

    private State state;
    private String message;

    public JobStatus(State state, String message) {
        this.state = state;
        this.message = message;
    }

    public State getState() {
        return state;
    }

    public String getMessage() {
        return message;
    }

    public void set(State state, String message) {
        this.state = state;
        this.message = message;
    }
}
