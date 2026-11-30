package com.f1tracker.app.data.model;

public class Race {
    private long id;
    private String name;
    private String circuit;
    private String raceDate;
    private String status;

    public long getId() { return id; }
    public String getName() { return name; }
    public String getCircuit() { return circuit; }
    public String getRaceDate() { return raceDate; }
    public String getStatus() { return status; }
}