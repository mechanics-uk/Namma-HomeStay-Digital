package com.nammahomestay.model;

public class SecretSpot {
    private String name;
    private String description;
    private String type; // "waterfall", "viewpoint", "temple", "forest"
    private String distance;

    public SecretSpot(String name, String description, String type, String distance) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.distance = distance;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getType() { return type; }
    public String getDistance() { return distance; }
}
